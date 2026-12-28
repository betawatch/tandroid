// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mu(y94 y94Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 7;
        this.d = y94Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        ccf ccfVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                cx0 cx0Var = (cx0) obj;
                while (i < i3 - i2) {
                    cx0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b6f.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new yv1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (nm.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                ge2 ge2Var = (ge2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = gj7.w1(i2).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ge2Var.z(i3);
                break;
            case 4:
                ae2 ae2Var = (ae2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = gj7.w1(i2).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ae2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                vo3 vo3Var = (vo3) obj;
                try {
                    SQLiteCursor queryFinalized = xl7.b0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    xo6 xo6Var = new xo6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (fj3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    wo3 wo3Var = new wo3();
                                    wo3Var.c = longValue;
                                    wo3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(wo3Var);
                                    xo6Var.k(wo3Var.c, wo3Var);
                                }
                            }
                            b = b3;
                        } else if (fj3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                wo3 wo3Var2 = new wo3();
                                wo3Var2.c = longValue;
                                wo3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(wo3Var2);
                                xo6Var.k(wo3Var2.c, wo3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                wo3 wo3Var22 = new wo3();
                                wo3Var22.c = longValue;
                                wo3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(wo3Var22);
                                xo6Var.k(wo3Var22.c, wo3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        xl7.b0(i3).W(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            wo3 wo3Var3 = (wo3) xo6Var.f(fj3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (wo3Var3 != null) {
                                wo3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        xl7.b0(i3).S(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            tub tubVar = (tub) arrayList7.get(i6);
                            long j2 = -tubVar.id;
                            if (tubVar.migrated_to != null) {
                                wo3 wo3Var4 = (wo3) xo6Var.f(j2);
                                xo6Var.l(j2);
                                if (wo3Var4 != null) {
                                    arrayList4.remove(wo3Var4);
                                }
                            } else {
                                wo3 wo3Var5 = (wo3) xo6Var.f(j2);
                                if (wo3Var5 != null) {
                                    wo3Var5.a = tubVar;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        xl7.b0(i3).n0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            qzc qzcVar = (qzc) arrayList5.get(i);
                            wo3 wo3Var6 = (wo3) xo6Var.f(qzcVar.id);
                            if (wo3Var6 != null) {
                                wo3Var6.a = qzcVar;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new a23((byte) 13));
                    nm.h3(new u03(vo3Var, arrayList4, xo6Var, (byte) 7));
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
                break;
            case 6:
                ea4 ea4Var = (ea4) obj;
                ea4Var.m.e(24, new ln0(i3, i2, b3));
                ea4Var.n1(2, 14, new vua(i3, i2));
                break;
            case 7:
                ((y94) obj).a.g1(i3, i2);
                break;
            case 8:
                zg6 zg6Var = (zg6) obj;
                if (zg6Var.d != i3 || zg6Var.e != i2) {
                    zg6Var.d = i3;
                    zg6Var.e = i2;
                    zg6Var.requestLayout();
                    ((tg6) zg6Var.a.a).n = 0L;
                    break;
                }
                break;
            case 9:
                MediaController mediaController = (MediaController) ((ne) obj).c;
                if (i3 == mediaController.o0 && i2 == 4 && (ccfVar = mediaController.n0) != null) {
                    try {
                        ccfVar.l0();
                        mediaController.n0 = null;
                        break;
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                        return;
                    }
                }
                break;
            case 10:
                ((sy6) obj).c0[i3] = i2;
                break;
            case 11:
                qb7 qb7Var = (qb7) ((ov) obj).j3;
                View b4 = qb7Var.b();
                ov ovVar = qb7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = ovVar.getPaddingTop();
                    int height = ovVar.getHeight() - ovVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        ovVar.scrollBy(0, i8);
                        break;
                    }
                }
                break;
            case 12:
                ((xp7) ((mk4) obj).a).d.f(i3, i2);
                break;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 14:
                ((jua) ((ti2) obj).c).d.f(i3, i2);
                break;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 16:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 17:
                die dieVar = (die) obj;
                dieVar.M = null;
                dieVar.e = i3;
                dieVar.f = i2;
                dieVar.g();
                dieVar.requestLayout();
                break;
            case 18:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ mu(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ mu(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}

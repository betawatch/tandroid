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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ av(md4 md4Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 7;
        this.d = md4Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        cke ckeVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                cy0 cy0Var = (cy0) obj;
                while (i < i3 - i2) {
                    cy0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", aee.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new qx1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (an.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                ng2 ng2Var = (ng2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = wp7.w1(i2).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ng2Var.w(i3);
                break;
            case 4:
                hg2 hg2Var = (hg2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = wp7.w1(i2).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                hg2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                vr3 vr3Var = (vr3) obj;
                try {
                    SQLiteCursor queryFinalized = ms7.b0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    dv6 dv6Var = new dv6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (cm3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    wr3 wr3Var = new wr3();
                                    wr3Var.c = longValue;
                                    wr3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(wr3Var);
                                    dv6Var.k(wr3Var.c, wr3Var);
                                }
                            }
                            b = b3;
                        } else if (cm3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                wr3 wr3Var2 = new wr3();
                                wr3Var2.c = longValue;
                                wr3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(wr3Var2);
                                dv6Var.k(wr3Var2.c, wr3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                wr3 wr3Var22 = new wr3();
                                wr3Var22.c = longValue;
                                wr3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(wr3Var22);
                                dv6Var.k(wr3Var22.c, wr3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        ms7.b0(i3).W(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            wr3 wr3Var3 = (wr3) dv6Var.f(cm3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (wr3Var3 != null) {
                                wr3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        ms7.b0(i3).S(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                wr3 wr3Var4 = (wr3) dv6Var.f(j2);
                                dv6Var.l(j2);
                                if (wr3Var4 != null) {
                                    arrayList4.remove(wr3Var4);
                                }
                            } else {
                                wr3 wr3Var5 = (wr3) dv6Var.f(j2);
                                if (wr3Var5 != null) {
                                    wr3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ms7.b0(i3).n0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            wr3 wr3Var6 = (wr3) dv6Var.f(user.id);
                            if (wr3Var6 != null) {
                                wr3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new u43((byte) 13));
                    an.h3(new o33(vr3Var, arrayList4, dv6Var, (byte) 7));
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
                break;
            case 6:
                sd4 sd4Var = (sd4) obj;
                sd4Var.m.e(24, new ho0(i3, i2, b3));
                sd4Var.n1(2, 14, new x4b(i3, i2));
                break;
            case 7:
                ((md4) obj).a.g1(i3, i2);
                break;
            case 8:
                dn6 dn6Var = (dn6) obj;
                if (dn6Var.d != i3 || dn6Var.e != i2) {
                    dn6Var.d = i3;
                    dn6Var.e = i2;
                    dn6Var.requestLayout();
                    ((xm6) dn6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 9:
                MediaController mediaController = (MediaController) ((re) obj).c;
                if (i3 == mediaController.o0 && i2 == 4 && (ckeVar = mediaController.n0) != null) {
                    try {
                        ckeVar.l0();
                        mediaController.n0 = null;
                        break;
                    } catch (Exception e2) {
                        lk4.g(e2, true);
                        return;
                    }
                }
                break;
            case 10:
                ((c57) obj).c0[i3] = i2;
                break;
            case 11:
                di7 di7Var = (di7) ((cw) obj).j3;
                View b4 = di7Var.b();
                cw cwVar = di7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = cwVar.getPaddingTop();
                    int height = cwVar.getHeight() - cwVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        cwVar.scrollBy(0, i8);
                        break;
                    }
                }
                break;
            case 12:
                ((nw7) ((jc5) obj).b).d.i(i3, i2);
                break;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 14:
                ((l4b) ((fl2) obj).c).d.i(i3, i2);
                break;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 16:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 17:
                ipd ipdVar = (ipd) obj;
                ipdVar.M = null;
                ipdVar.e = i3;
                ipdVar.f = i2;
                ipdVar.g();
                ipdVar.requestLayout();
                break;
            case 18:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ av(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ av(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}

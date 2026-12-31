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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nu(y74 y74Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 7;
        this.d = y74Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        bof bofVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                sw0 sw0Var = (sw0) obj;
                while (i < i3 - i2) {
                    sw0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", zhf.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new wu1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (pm.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                xc2 xc2Var = (xc2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = gg7.w1(i2).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                xc2Var.Q(i3);
                break;
            case 4:
                rc2 rc2Var = (rc2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = gg7.w1(i2).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                rc2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                gn3 gn3Var = (gn3) obj;
                try {
                    SQLiteCursor queryFinalized = wi7.c0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    bm6 bm6Var = new bm6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (nth.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    hn3 hn3Var = new hn3();
                                    hn3Var.c = longValue;
                                    hn3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(hn3Var);
                                    bm6Var.k(hn3Var.c, hn3Var);
                                }
                            }
                            b = b3;
                        } else if (nth.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                hn3 hn3Var2 = new hn3();
                                hn3Var2.c = longValue;
                                hn3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(hn3Var2);
                                bm6Var.k(hn3Var2.c, hn3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                hn3 hn3Var22 = new hn3();
                                hn3Var22.c = longValue;
                                hn3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(hn3Var22);
                                bm6Var.k(hn3Var22.c, hn3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        wi7.c0(i3).X(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            hn3 hn3Var3 = (hn3) bm6Var.f(nth.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (hn3Var3 != null) {
                                hn3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        wi7.c0(i3).T(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            iqb iqbVar = (iqb) arrayList7.get(i6);
                            long j2 = -iqbVar.id;
                            if (iqbVar.migrated_to != null) {
                                hn3 hn3Var4 = (hn3) bm6Var.f(j2);
                                bm6Var.l(j2);
                                if (hn3Var4 != null) {
                                    arrayList4.remove(hn3Var4);
                                }
                            } else {
                                hn3 hn3Var5 = (hn3) bm6Var.f(j2);
                                if (hn3Var5 != null) {
                                    hn3Var5.a = iqbVar;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        wi7.c0(i3).o0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            s8d s8dVar = (s8d) arrayList5.get(i);
                            hn3 hn3Var6 = (hn3) bm6Var.f(s8dVar.id);
                            if (hn3Var6 != null) {
                                hn3Var6.a = s8dVar;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new m03((byte) 13));
                    pm.h3(new ov2(gn3Var, arrayList4, bm6Var, (byte) 8));
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
                break;
            case 6:
                e84 e84Var = (e84) obj;
                e84Var.m.e(24, new fn0(i3, i2, b3));
                e84Var.n1(2, 14, new ypa(i3, i2));
                break;
            case 7:
                ((y74) obj).a.g1(i3, i2);
                break;
            case 8:
                pd6 pd6Var = (pd6) obj;
                if (pd6Var.d != i3 || pd6Var.e != i2) {
                    pd6Var.d = i3;
                    pd6Var.e = i2;
                    pd6Var.requestLayout();
                    ((jd6) pd6Var.a.a).n = 0L;
                    break;
                }
                break;
            case 9:
                MediaController mediaController = (MediaController) ((pe) obj).c;
                if (i3 == mediaController.o0 && i2 == 4 && (bofVar = mediaController.n0) != null) {
                    try {
                        bofVar.l0();
                        mediaController.n0 = null;
                        break;
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        return;
                    }
                }
                break;
            case 10:
                ((cw6) obj).c0[i3] = i2;
                break;
            case 11:
                s87 s87Var = (s87) ((pv) obj).j3;
                View b4 = s87Var.b();
                pv pvVar = s87Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = pvVar.getPaddingTop();
                    int height = pvVar.getHeight() - pvVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        pvVar.scrollBy(0, i8);
                        break;
                    }
                }
                break;
            case 12:
                ((xm7) ((ej4) obj).b).d.g(i3, i2);
                break;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 14:
                ((mpa) ((hh2) obj).c).d.g(i3, i2);
                break;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 16:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 17:
                due dueVar = (due) obj;
                dueVar.M = null;
                dueVar.e = i3;
                dueVar.f = i2;
                dueVar.g();
                dueVar.requestLayout();
                break;
            case 18:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ nu(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ nu(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}

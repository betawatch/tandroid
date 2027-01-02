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
import org.telegram.ui.ActionBar.e;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nu(g64 g64Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 7;
        this.d = g64Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        aof aofVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                ow0 ow0Var = (ow0) obj;
                while (i < i3 - i2) {
                    ow0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yhf.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new ku1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (pm.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                cc2 cc2Var = (cc2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = rd7.w1(i2).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                cc2Var.F(i3);
                break;
            case 4:
                xb2 xb2Var = (xb2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = rd7.w1(i2).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                xb2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                zl3 zl3Var = (zl3) obj;
                try {
                    SQLiteCursor queryFinalized = hg7.c0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    xj6 xj6Var = new xj6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (pth.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    am3 am3Var = new am3();
                                    am3Var.c = longValue;
                                    am3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(am3Var);
                                    xj6Var.k(am3Var.c, am3Var);
                                }
                            }
                            b = b3;
                        } else if (pth.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                am3 am3Var2 = new am3();
                                am3Var2.c = longValue;
                                am3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(am3Var2);
                                xj6Var.k(am3Var2.c, am3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                am3 am3Var22 = new am3();
                                am3Var22.c = longValue;
                                am3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(am3Var22);
                                xj6Var.k(am3Var22.c, am3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        hg7.c0(i3).X(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            am3 am3Var3 = (am3) xj6Var.f(pth.E(((eub) arrayList6.get(i5)).id));
                            if (am3Var3 != null) {
                                am3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        hg7.c0(i3).T(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            jlb jlbVar = (jlb) arrayList7.get(i6);
                            long j2 = -jlbVar.id;
                            if (jlbVar.migrated_to != null) {
                                am3 am3Var4 = (am3) xj6Var.f(j2);
                                xj6Var.l(j2);
                                if (am3Var4 != null) {
                                    arrayList4.remove(am3Var4);
                                }
                            } else {
                                am3 am3Var5 = (am3) xj6Var.f(j2);
                                if (am3Var5 != null) {
                                    am3Var5.a = jlbVar;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        hg7.c0(i3).o0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            w8d w8dVar = (w8d) arrayList5.get(i);
                            am3 am3Var6 = (am3) xj6Var.f(w8dVar.id);
                            if (am3Var6 != null) {
                                am3Var6.a = w8dVar;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new mz2((byte) 13));
                    pm.h3(new qu2(zl3Var, arrayList4, xj6Var, (byte) 7));
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
                break;
            case 6:
                m64 m64Var = (m64) obj;
                m64Var.m.e(24, new cn0(i3, i2, b3));
                m64Var.n1(2, 14, new bla(i3, i2));
                break;
            case 7:
                ((g64) obj).a.g1(i3, i2);
                break;
            case 8:
                nb6 nb6Var = (nb6) obj;
                if (nb6Var.d != i3 || nb6Var.e != i2) {
                    nb6Var.d = i3;
                    nb6Var.e = i2;
                    nb6Var.requestLayout();
                    ((hb6) nb6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 9:
                MediaController mediaController = (MediaController) ((pe) obj).c;
                if (i3 == mediaController.o0 && i2 == 4 && (aofVar = mediaController.n0) != null) {
                    try {
                        aofVar.l0();
                        mediaController.n0 = null;
                        break;
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        return;
                    }
                }
                break;
            case 10:
                ((ut6) obj).c0[i3] = i2;
                break;
            case 11:
                f67 f67Var = (f67) ((pv) obj).j3;
                View b4 = f67Var.b();
                pv pvVar = f67Var.f;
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
                ((ik7) ((ya3) obj).b).d.h(i3, i2);
                break;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 14:
                ((pka) ((mg2) obj).c).d.h(i3, i2);
                break;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 16:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 17:
                hue hueVar = (hue) obj;
                hueVar.M = null;
                hueVar.e = i3;
                hueVar.f = i2;
                hueVar.g();
                hueVar.requestLayout();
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

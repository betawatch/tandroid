// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.car.app.hardware.common.CarResultStub;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii implements re, ii9, ze9, Continuation, jw2, NativeLifecycleLock.NativePointerCallable, g2f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ii(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override // ii9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (y41) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // jw2
    public final void b(qzc qzcVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.I1;
        rzc c2 = gj7.w1(launchActivity.S).c2(qzcVar.id);
        yhf.m(qzcVar, this.b, c2 != null && c2.video_calls_available, launchActivity, c2, j5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // ze9
    public final void e(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        wie wieVar = (wie) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z = v22Var.Z0;
            e eVar = v22Var.n1;
            if (z) {
                return;
            }
            e R = eVar == null ? LaunchActivity.R() : eVar;
            if (R == null || (view instanceof ny4)) {
                return;
            }
            g72 g72Var = chatAttachAlertPhotoLayout.V;
            try {
                if (g72Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
                    R.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    return;
                }
                if (chatAttachAlertPhotoLayout.k1) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        R.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        return;
                    } else {
                        R.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                boolean z2 = g72Var.f;
                if (z2 && i == chatAttachAlertPhotoLayout.a1) {
                    chatAttachAlertPhotoLayout.H0();
                    return;
                }
                boolean z3 = this.b;
                if (i == 0 && z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                    chatAttachAlertPhotoLayout.H0();
                    return;
                }
                int i3 = (!z2 || i <= chatAttachAlertPhotoLayout.a1) ? i : i - 1;
                if (chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && z3) {
                    i3--;
                }
                yv1 yv1Var = null;
                if (chatAttachAlertPhotoLayout.E1) {
                    if (i3 == 0) {
                        if (!(view instanceof rd0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.Q0((rd0) view, null, 0L);
                        v22Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof uu6) {
                    final uu6 uu6Var = (uu6) allPhotosArray.get(i3);
                    if (!uu6Var.h()) {
                        chatAttachAlertPhotoLayout.H1 = uu6Var;
                        final int i4 = i3;
                        uu6Var.j(new Runnable() { // from class: i62
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                v22 v22Var2 = chatAttachAlertPhotoLayout2.d;
                                uu6 uu6Var2 = chatAttachAlertPhotoLayout2.H1;
                                uu6 uu6Var3 = uu6Var;
                                if (uu6Var2 == uu6Var3) {
                                    chatAttachAlertPhotoLayout2.H1 = null;
                                    if (v22Var2.Z0 || !v22Var2.isShowing() || v22Var2.K1 != chatAttachAlertPhotoLayout2 || PhotoViewer.s0().W0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != uu6Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.G1.e(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                p22 p22Var = v22Var.g3;
                if (p22Var != null && p22Var.K1() && (allPhotosArray.get(i3) instanceof uu6)) {
                    uu6 uu6Var2 = (uu6) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (uu6Var2 != null) {
                        chatAttachAlertPhotoLayout.f0(uu6Var2, -1);
                    }
                    v22Var.B();
                    v22Var.g3.r1(7, true, true, 0, 0, 0L, v22Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.U1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.s0().U1(null, R, wieVar);
                PhotoViewer.s0().V1(v22Var);
                PhotoViewer s0 = PhotoViewer.s0();
                int i5 = v22Var.Z2;
                boolean z4 = v22Var.a3;
                s0.h = i5;
                s0.n = z4;
                if (v22Var.J0 && v22Var.K0) {
                    i2 = 11;
                    if (eVar instanceof yv1) {
                        yv1Var = (yv1) eVar;
                    }
                } else if (v22Var.c2 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof yv1) {
                        yv1Var = (yv1) eVar;
                    } else if (!v22Var.a1) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!v22Var.g3.a0()) {
                    nm.x1(R.getFragmentView().findFocus());
                    v22Var.j(v22Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof uu6) {
                        ((uu6) obj).a = v22Var.j0().getText();
                    }
                    if (obj instanceof yu6) {
                        ((yu6) obj).I = v22Var.j0().getText();
                    }
                }
                if (v22Var.U0 != null) {
                    v22Var.U0.e = allPhotosArray.get(i3) instanceof uu6 ? ((uu6) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof uu6) && ((uu6) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof uu6) && chatAttachAlertPhotoLayout.o0((uu6) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.O0(i3, false);
                }
                nm.i3(new j62(chatAttachAlertPhotoLayout, i2, R, allPhotosArray, i3, yv1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // g2f
    public final void f(y2c y2cVar) {
        c3b c3bVar = (c3b) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        eld eldVar = new eld();
        eldVar.password = y2cVar;
        eldVar.period = 600;
        ConnectionsManager.getInstance(c3bVar.a).sendRequest(eldVar, new jza(c3bVar, twoStepVerificationActivity, this.b, (byte) 1));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (suh.a() && ((Integer) task.getResult()).intValue() == 402) ? v37.f((Context) this.c, (Intent) this.d, this.b).continueWith(new lc((byte) 1), new as3((byte) 26)) : task;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                qzc qzcVar = (qzc) this.d;
                boolean z = this.b;
                rzc c2 = eVar.getMessagesController().c2(qzcVar.id);
                yhf.m(qzcVar, z, c2 != null && c2.video_calls_available, eVar.getParentActivity(), c2, eVar.getAccountInstance());
                break;
            case 1:
                k61 k61Var = (k61) this.c;
                (!this.b ? k61Var.k : k61Var.j).remove(Long.valueOf(((d3f) this.d).y));
                k61Var.e.run();
                break;
            case 2:
                za1 za1Var = (za1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    za1Var.getClass();
                    boolean z3 = zArr[0];
                    kwd kwdVar = new kwd();
                    kwdVar.revoke = z3;
                    za1Var.getConnectionsManager().sendRequest(kwdVar, new ka1(za1Var, z3, b));
                    za1Var.x.clear();
                    za1Var.y = false;
                    za1Var.I = true;
                    za1Var.w.setVisibility(8);
                    za1Var.c.j3.O(true);
                } else {
                    za1Var.getMessagesController().X(new ArrayList(za1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                za1Var.m0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                u98 u98Var = (u98) this.c;
                cnc cncVar = (cnc) this.d;
                boolean z4 = this.b;
                u98Var.J1();
                u98Var.k1(cncVar, null, null, true, new m88(u98Var, (byte) 5), new p88(u98Var, (byte) 6), z4);
                break;
            case 4:
                ((eg1) this.c).a.w0((g1d) this.d, this.b, true);
                break;
            case 6:
                lb2 lb2Var = (lb2) this.c;
                g1d g1dVar = (g1d) this.d;
                boolean z5 = this.b;
                mb2 mb2Var = lb2Var.a;
                mb2Var.I1(g1dVar, z5, true);
                mb2Var.l3.j0();
                break;
            case 8:
                hk4 hk4Var = (hk4) this.c;
                zj4 zj4Var = (zj4) this.d;
                boolean z6 = this.b;
                short s = zj4Var.j;
                if (s > 0) {
                    hk4Var.H &= ~s;
                } else {
                    (z6 ? hk4Var.J : hk4Var.K).remove(Long.valueOf(zj4Var.h));
                }
                hk4Var.u0();
                hk4Var.K0();
                hk4Var.t0(true);
                if (z6) {
                    hk4Var.B0(1, false);
                    break;
                }
                break;
            case 10:
                boolean z7 = this.b;
                String str = (String) this.d;
                e eVar2 = (e) this.c;
                try {
                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                    Locale locale = Locale.US;
                    String str2 = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                    Intent intent = new Intent("android.intent.action.SENDTO");
                    intent.setData(Uri.parse("mailto:"));
                    intent.putExtra("android.intent.extra.EMAIL", new String[]{z7 ? "recover@telegram.org" : "login@stel.com"});
                    if (z7) {
                        intent.putExtra("android.intent.extra.SUBJECT", "Banned phone number: " + str);
                        intent.putExtra("android.intent.extra.TEXT", "I'm trying to use my mobile phone number: " + str + "\nBut Telegram says it's banned. Please help.\n\nApp version: " + str2 + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault());
                    } else {
                        intent.putExtra("android.intent.extra.SUBJECT", "Invalid phone number: " + str);
                        intent.putExtra("android.intent.extra.TEXT", "I'm trying to use my mobile phone number: " + str + "\nBut Telegram says it's invalid. Please help.\n\nApp version: " + str2 + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault());
                    }
                    eVar2.getParentActivity().startActivity(Intent.createChooser(intent, "Send email..."));
                    break;
                } catch (Exception unused) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                    alertDialog$Builder.a.V = ki6.M0(2131745632, null);
                    alertDialog$Builder.a.X = ki6.M0(2131747768, "NoMailInstalled");
                    alertDialog$Builder.j(ki6.M0(2131747396, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override // ze9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ ii(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ ii(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
    }
}

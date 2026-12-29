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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii implements re, ak9, rg9, Continuation, kw2, NativeLifecycleLock.NativePointerCallable, y5f {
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

    @Override // ak9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (z41) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // kw2
    public final void b(k2d k2dVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.I1;
        l2d c2 = mk7.w1(launchActivity.S).c2(k2dVar.id);
        ulf.m(k2dVar, this.b, c2 != null && c2.video_calls_available, launchActivity, c2, j5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // rg9
    public final void e(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        ule uleVar = (ule) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z = w22Var.Z0;
            e eVar = w22Var.n1;
            if (z) {
                return;
            }
            e R = eVar == null ? LaunchActivity.R() : eVar;
            if (R == null || (view instanceof oy4)) {
                return;
            }
            h72 h72Var = chatAttachAlertPhotoLayout.V;
            try {
                if (h72Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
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
                boolean z2 = h72Var.f;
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
                        w22Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof bw6) {
                    final bw6 bw6Var = (bw6) allPhotosArray.get(i3);
                    if (!bw6Var.h()) {
                        chatAttachAlertPhotoLayout.H1 = bw6Var;
                        final int i4 = i3;
                        bw6Var.j(new Runnable() { // from class: j62
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                w22 w22Var2 = chatAttachAlertPhotoLayout2.d;
                                bw6 bw6Var2 = chatAttachAlertPhotoLayout2.H1;
                                bw6 bw6Var3 = bw6Var;
                                if (bw6Var2 == bw6Var3) {
                                    chatAttachAlertPhotoLayout2.H1 = null;
                                    if (w22Var2.Z0 || !w22Var2.isShowing() || w22Var2.K1 != chatAttachAlertPhotoLayout2 || PhotoViewer.s0().W0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != bw6Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.G1.e(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                q22 q22Var = w22Var.g3;
                if (q22Var != null && q22Var.L1() && (allPhotosArray.get(i3) instanceof bw6)) {
                    bw6 bw6Var2 = (bw6) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (bw6Var2 != null) {
                        chatAttachAlertPhotoLayout.f0(bw6Var2, -1);
                    }
                    w22Var.B();
                    w22Var.g3.r1(7, true, true, 0, 0, 0L, w22Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.U1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.s0().U1(null, R, uleVar);
                PhotoViewer.s0().V1(w22Var);
                PhotoViewer s0 = PhotoViewer.s0();
                int i5 = w22Var.Z2;
                boolean z4 = w22Var.a3;
                s0.h = i5;
                s0.n = z4;
                if (w22Var.J0 && w22Var.K0) {
                    i2 = 11;
                    if (eVar instanceof yv1) {
                        yv1Var = (yv1) eVar;
                    }
                } else if (w22Var.c2 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof yv1) {
                        yv1Var = (yv1) eVar;
                    } else if (!w22Var.a1) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!w22Var.g3.Z()) {
                    nm.x1(R.getFragmentView().findFocus());
                    w22Var.j(w22Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof bw6) {
                        ((bw6) obj).a = w22Var.j0().getText();
                    }
                    if (obj instanceof fw6) {
                        ((fw6) obj).I = w22Var.j0().getText();
                    }
                }
                if (w22Var.U0 != null) {
                    w22Var.U0.e = allPhotosArray.get(i3) instanceof bw6 ? ((bw6) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof bw6) && ((bw6) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof bw6) && chatAttachAlertPhotoLayout.o0((bw6) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.O0(i3, false);
                }
                nm.i3(new k62(chatAttachAlertPhotoLayout, i2, R, allPhotosArray, i3, yv1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // y5f
    public final void f(p5c p5cVar) {
        v4b v4bVar = (v4b) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        znd zndVar = new znd();
        zndVar.password = p5cVar;
        zndVar.period = 600;
        ConnectionsManager.getInstance(v4bVar.a).sendRequest(zndVar, new d1b(v4bVar, twoStepVerificationActivity, this.b, (byte) 1));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (kyh.a() && ((Integer) task.getResult()).intValue() == 402) ? c57.f((Context) this.c, (Intent) this.d, this.b).continueWith(new lc((byte) 1), new bs3((byte) 25)) : task;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                k2d k2dVar = (k2d) this.d;
                boolean z = this.b;
                l2d c2 = eVar.getMessagesController().c2(k2dVar.id);
                ulf.m(k2dVar, z, c2 != null && c2.video_calls_available, eVar.getParentActivity(), c2, eVar.getAccountInstance());
                break;
            case 1:
                l61 l61Var = (l61) this.c;
                (!this.b ? l61Var.k : l61Var.j).remove(Long.valueOf(((v6f) this.d).y));
                l61Var.e.run();
                break;
            case 2:
                ab1 ab1Var = (ab1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    ab1Var.getClass();
                    boolean z3 = zArr[0];
                    fzd fzdVar = new fzd();
                    fzdVar.revoke = z3;
                    ab1Var.getConnectionsManager().sendRequest(fzdVar, new la1(ab1Var, z3, b));
                    ab1Var.x.clear();
                    ab1Var.y = false;
                    ab1Var.I = true;
                    ab1Var.w.setVisibility(8);
                    ab1Var.c.j3.O(true);
                } else {
                    ab1Var.getMessagesController().X(new ArrayList(ab1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                ab1Var.m0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                mb8 mb8Var = (mb8) this.c;
                upc upcVar = (upc) this.d;
                boolean z4 = this.b;
                mb8Var.J1();
                mb8Var.k1(upcVar, null, null, true, new ea8(mb8Var, (byte) 5), new ha8(mb8Var, (byte) 6), z4);
                break;
            case 4:
                ((fg1) this.c).a.w0((a4d) this.d, this.b, true);
                break;
            case 6:
                mb2 mb2Var = (mb2) this.c;
                a4d a4dVar = (a4d) this.d;
                boolean z5 = this.b;
                nb2 nb2Var = mb2Var.a;
                nb2Var.I1(a4dVar, z5, true);
                nb2Var.l3.j0();
                break;
            case 8:
                ik4 ik4Var = (ik4) this.c;
                ak4 ak4Var = (ak4) this.d;
                boolean z6 = this.b;
                short s = ak4Var.j;
                if (s > 0) {
                    ik4Var.H &= ~s;
                } else {
                    (z6 ? ik4Var.J : ik4Var.K).remove(Long.valueOf(ak4Var.h));
                }
                ik4Var.u0();
                ik4Var.K0();
                ik4Var.t0(true);
                if (z6) {
                    ik4Var.B0(1, false);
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
                    alertDialog$Builder.a.V = fj6.M0(2131745599, null);
                    alertDialog$Builder.a.X = fj6.M0(2131747735, "NoMailInstalled");
                    alertDialog$Builder.j(fj6.M0(2131747363, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override // rg9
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

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}

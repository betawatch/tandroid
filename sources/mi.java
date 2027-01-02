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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi implements te, xa9, p79, Continuation, xt2, NativeLifecycleLock.NativePointerCallable, cef {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mi(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // xa9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (h41) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // xt2
    public final void b(w8d w8dVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.I1;
        x8d c2 = rd7.w1(launchActivity.S).c2(w8dVar.id);
        efi.m(w8dVar, this.b, c2 != null && c2.video_calls_available, launchActivity, c2, l5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // cef
    public final void e(yyb yybVar) {
        bta btaVar = (bta) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        gxd gxdVar = new gxd();
        gxdVar.password = yybVar;
        gxdVar.period = 600;
        ConnectionsManager.getInstance(btaVar.a).sendRequest(gxdVar, new tpa(btaVar, twoStepVerificationActivity, this.b, (byte) 1));
    }

    @Override // p79
    public final void g(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        ave aveVar = (ave) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z = f12Var.Z0;
            e eVar = f12Var.n1;
            if (z) {
                return;
            }
            e R = eVar == null ? LaunchActivity.R() : eVar;
            if (R == null || (view instanceof eu4)) {
                return;
            }
            p52 p52Var = chatAttachAlertPhotoLayout.V;
            try {
                if (p52Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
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
                boolean z2 = p52Var.f;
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
                ku1 ku1Var = null;
                if (chatAttachAlertPhotoLayout.E1) {
                    if (i3 == 0) {
                        if (!(view instanceof ld0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.Q0((ld0) view, null, 0L);
                        f12Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof vp6) {
                    final vp6 vp6Var = (vp6) allPhotosArray.get(i3);
                    if (!vp6Var.h()) {
                        chatAttachAlertPhotoLayout.H1 = vp6Var;
                        final int i4 = i3;
                        vp6Var.j(new Runnable() { // from class: s42
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                f12 f12Var2 = chatAttachAlertPhotoLayout2.d;
                                vp6 vp6Var2 = chatAttachAlertPhotoLayout2.H1;
                                vp6 vp6Var3 = vp6Var;
                                if (vp6Var2 == vp6Var3) {
                                    chatAttachAlertPhotoLayout2.H1 = null;
                                    if (f12Var2.Z0 || !f12Var2.isShowing() || f12Var2.K1 != chatAttachAlertPhotoLayout2 || PhotoViewer.s0().W0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != vp6Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.G1.g(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                z02 z02Var = f12Var.g3;
                if (z02Var != null && z02Var.s2() && (allPhotosArray.get(i3) instanceof vp6)) {
                    vp6 vp6Var2 = (vp6) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (vp6Var2 != null) {
                        chatAttachAlertPhotoLayout.e0(vp6Var2, -1);
                    }
                    f12Var.B();
                    f12Var.g3.T1(7, true, true, 0, 0, 0L, f12Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.U1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.s0().U1(null, R, aveVar);
                PhotoViewer.s0().V1(f12Var);
                PhotoViewer s0 = PhotoViewer.s0();
                int i5 = f12Var.Z2;
                boolean z4 = f12Var.a3;
                s0.h = i5;
                s0.n = z4;
                if (f12Var.J0 && f12Var.K0) {
                    i2 = 11;
                    if (eVar instanceof ku1) {
                        ku1Var = (ku1) eVar;
                    }
                } else if (f12Var.c2 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof ku1) {
                        ku1Var = (ku1) eVar;
                    } else if (!f12Var.a1) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!f12Var.g3.x0()) {
                    pm.x1(R.getFragmentView().findFocus());
                    f12Var.j(f12Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof vp6) {
                        ((vp6) obj).a = f12Var.j0().getText();
                    }
                    if (obj instanceof zp6) {
                        ((zp6) obj).I = f12Var.j0().getText();
                    }
                }
                if (f12Var.U0 != null) {
                    f12Var.U0.e = allPhotosArray.get(i3) instanceof vp6 ? ((vp6) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof vp6) && ((vp6) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof vp6) && chatAttachAlertPhotoLayout.o0((vp6) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.O0(i3, false);
                }
                pm.i3(new t42(chatAttachAlertPhotoLayout, i2, R, allPhotosArray, i3, ku1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                w8d w8dVar = (w8d) this.d;
                boolean z = this.b;
                x8d c2 = eVar.getMessagesController().c2(w8dVar.id);
                efi.m(w8dVar, z, c2 != null && c2.video_calls_available, eVar.getParentActivity(), c2, eVar.getAccountInstance());
                break;
            case 1:
                t51 t51Var = (t51) this.c;
                (!this.b ? t51Var.k : t51Var.j).remove(Long.valueOf(((zef) this.d).y));
                t51Var.e.run();
                break;
            case 2:
                fa1 fa1Var = (fa1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    fa1Var.getClass();
                    boolean z3 = zArr[0];
                    l8e l8eVar = new l8e();
                    l8eVar.revoke = z3;
                    fa1Var.getConnectionsManager().sendRequest(l8eVar, new r91(fa1Var, z3, b));
                    fa1Var.x.clear();
                    fa1Var.y = false;
                    fa1Var.I = true;
                    fa1Var.w.setVisibility(8);
                    fa1Var.c.j3.O(true);
                } else {
                    fa1Var.getMessagesController().X(new ArrayList(fa1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                fa1Var.k0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                i48 i48Var = (i48) this.c;
                vtc vtcVar = (vtc) this.d;
                boolean z4 = this.b;
                i48Var.J1();
                i48Var.k1(vtcVar, null, null, true, new b38(i48Var, (byte) 5), new e38(i48Var, (byte) 6), z4);
                break;
            case 4:
                ((sf1) ((kf1) this.c).b).w0((wad) this.d, this.b, true);
                break;
            case 6:
                kf1 kf1Var = (kf1) this.c;
                wad wadVar = (wad) this.d;
                boolean z5 = this.b;
                l92 l92Var = (l92) kf1Var.b;
                l92Var.I1(wadVar, z5, true);
                l92Var.l3.h0();
                break;
            case 8:
                fg4 fg4Var = (fg4) this.c;
                ag4 ag4Var = (ag4) this.d;
                boolean z6 = this.b;
                short s = ag4Var.j;
                if (s > 0) {
                    fg4Var.H &= ~s;
                } else {
                    (z6 ? fg4Var.J : fg4Var.K).remove(Long.valueOf(ag4Var.h));
                }
                fg4Var.u0();
                fg4Var.K0();
                fg4Var.t0(true);
                if (z6) {
                    fg4Var.B0(1, false);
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
                    alertDialog$Builder.a.V = md6.M0(2131745599, null);
                    alertDialog$Builder.a.X = md6.M0(2131747735, "NoMailInstalled");
                    alertDialog$Builder.j(md6.M0(2131747363, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (x6i.a() && ((Integer) task.getResult()).intValue() == 402) ? xy6.g((Context) this.c, (Intent) this.d, this.b).continueWith(new mc((byte) 1), new cp3((byte) 25)) : task;
    }

    public /* synthetic */ mi(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ mi(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}

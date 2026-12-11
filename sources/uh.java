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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh implements ud, xh9, ne9, Continuation, qw2, NativeLifecycleLock.NativePointerCallable, jfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uh(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override // xh9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (q41) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // qw2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.D1;
        TLRPC.UserFull Y1 = li7.s1(launchActivity.P).Y1(user.id);
        gtc.m(user, this.b, Y1 != null && Y1.video_calls_available, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override // ne9
    public final void c(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        ewb ewbVar = (ewb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.H0) {
            boolean z = b32Var.W0;
            e eVar = b32Var.k1;
            if (z) {
                return;
            }
            e Q = eVar == null ? LaunchActivity.Q() : eVar;
            if (Q == null || (view instanceof uw4)) {
                return;
            }
            n72 n72Var = chatAttachAlertPhotoLayout.S;
            try {
                if (n72Var.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && i == 0 && chatAttachAlertPhotoLayout.a1) {
                    Q.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    return;
                }
                if (chatAttachAlertPhotoLayout.b1) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        Q.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        return;
                    } else {
                        Q.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                boolean z2 = n72Var.f;
                if (z2 && i == chatAttachAlertPhotoLayout.Y0) {
                    chatAttachAlertPhotoLayout.B0();
                    return;
                }
                boolean z3 = this.b;
                if (i == 0 && z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                    chatAttachAlertPhotoLayout.B0();
                    return;
                }
                int i3 = (!z2 || i <= chatAttachAlertPhotoLayout.Y0) ? i : i - 1;
                if (chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && z3) {
                    i3--;
                }
                hw1 hw1Var = null;
                if (chatAttachAlertPhotoLayout.v1) {
                    if (i3 == 0) {
                        if (!(view instanceof yc0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.K0((yc0) view, null, 0L);
                        b32Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof vt6) {
                    final vt6 vt6Var = (vt6) allPhotosArray.get(i3);
                    if (!vt6Var.h()) {
                        chatAttachAlertPhotoLayout.y1 = vt6Var;
                        final int i4 = i3;
                        vt6Var.j(new Runnable() { // from class: q62
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                b32 b32Var2 = chatAttachAlertPhotoLayout2.d;
                                vt6 vt6Var2 = chatAttachAlertPhotoLayout2.y1;
                                vt6 vt6Var3 = vt6Var;
                                if (vt6Var2 == vt6Var3) {
                                    chatAttachAlertPhotoLayout2.y1 = null;
                                    if (b32Var2.W0 || !b32Var2.isShowing() || b32Var2.H1 != chatAttachAlertPhotoLayout2 || PhotoViewer.r0().V0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != vt6Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.x1.c(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                v22 v22Var = b32Var.d3;
                if (v22Var != null && v22Var.E0() && (allPhotosArray.get(i3) instanceof vt6)) {
                    vt6 vt6Var2 = (vt6) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (vt6Var2 != null) {
                        chatAttachAlertPhotoLayout.e0(vt6Var2, -1);
                    }
                    b32Var.C();
                    b32Var.d3.D0(7, true, true, 0, 0, 0L, b32Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.K1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.r0().T1(null, Q, ewbVar);
                PhotoViewer.r0().U1(b32Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i5 = b32Var.W2;
                boolean z4 = b32Var.X2;
                r0.h = i5;
                r0.n = z4;
                if (b32Var.G0 && b32Var.H0) {
                    i2 = 11;
                    if (eVar instanceof hw1) {
                        hw1Var = (hw1) eVar;
                    }
                } else if (b32Var.Z1 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof hw1) {
                        hw1Var = (hw1) eVar;
                    } else if (!b32Var.X0) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!b32Var.d3.w()) {
                    am.w1(Q.getFragmentView().findFocus());
                    b32Var.j(b32Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof vt6) {
                        ((vt6) obj).a = b32Var.j0().getText();
                    }
                    if (obj instanceof zt6) {
                        ((zt6) obj).I = b32Var.j0().getText();
                    }
                }
                if (b32Var.R0 != null) {
                    b32Var.R0.e = allPhotosArray.get(i3) instanceof vt6 ? ((vt6) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof vt6) && ((vt6) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof vt6) && chatAttachAlertPhotoLayout.m0((vt6) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.I0(i3, false);
                }
                am.g3(new r62(chatAttachAlertPhotoLayout, i2, Q, allPhotosArray, i3, hw1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // jfc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        d3b d3bVar = (d3b) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(d3bVar.a).sendRequest(gettmppassword, new v0b(d3bVar, twoStepVerificationActivity, this.b, (byte) 0));
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z = this.b;
                TLRPC.UserFull Y1 = eVar.getMessagesController().Y1(user.id);
                gtc.m(user, z, Y1 != null && Y1.video_calls_available, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                break;
            case 1:
                d61 d61Var = (d61) this.c;
                (!this.b ? d61Var.k : d61Var.j).remove(Long.valueOf(((ggc) this.d).y));
                d61Var.e.run();
                break;
            case 2:
                ta1 ta1Var = (ta1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    ta1Var.getClass();
                    boolean z3 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z3;
                    ta1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new ca1(b, ta1Var, z3));
                    ta1Var.x.clear();
                    ta1Var.y = false;
                    ta1Var.F = true;
                    ta1Var.w.setVisibility(8);
                    ta1Var.c.h3.O(true);
                } else {
                    ta1Var.getMessagesController().X(new ArrayList(ta1Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                ta1Var.f0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                m88 m88Var = (m88) this.c;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.d;
                boolean z4 = this.b;
                m88Var.C1();
                m88Var.d1(tL_secureRequiredType, null, null, true, new c78(m88Var, (byte) 4), new f78(m88Var, (byte) 6), z4);
                break;
            case 4:
                ((vf1) this.c).a.p0((TLRPC.TL_username) this.d, this.b, true);
                break;
            case 6:
                ob2 ob2Var = (ob2) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                boolean z5 = this.b;
                qb2 qb2Var = ob2Var.a;
                qb2Var.G1(tL_username, z5, true);
                qb2Var.j3.c0();
                break;
            case 8:
                yi4 yi4Var = (yi4) this.c;
                oi4 oi4Var = (oi4) this.d;
                boolean z6 = this.b;
                short s = oi4Var.j;
                if (s > 0) {
                    yi4Var.E &= ~s;
                } else {
                    (z6 ? yi4Var.G : yi4Var.H).remove(Long.valueOf(oi4Var.h));
                }
                yi4Var.n0();
                yi4Var.D0();
                yi4Var.m0(true);
                if (z6) {
                    yi4Var.u0(1, false);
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
                    alertDialog$Builder.a.S = jh6.M0(2131745726, null);
                    alertDialog$Builder.a.U = jh6.M0(2131747861, "NoMailInstalled");
                    alertDialog$Builder.j(jh6.M0(2131747489, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (a5f.a() && ((Integer) task.getResult()).intValue() == 402) ? w27.e((Context) this.c, (Intent) this.d, this.b).continueWith(new sc((byte) 1), new fu3((byte) 21)) : task;
    }

    public /* synthetic */ uh(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ uh(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}

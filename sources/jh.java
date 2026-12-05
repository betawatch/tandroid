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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh implements nd, sg9, id9, Continuation, iw2, NativeLifecycleLock.NativePointerCallable, qec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jh(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override // sg9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (g41) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // iw2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Y1 = kh7.s1(launchActivity.P).Y1(user.id);
        psc.m(user, this.b, Y1 != null && Y1.video_calls_available, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
    public final void f(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        hvb hvbVar = (hvb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.H0) {
            boolean z = w22Var.W0;
            e eVar = w22Var.k1;
            if (z) {
                return;
            }
            e Q = eVar == null ? LaunchActivity.Q() : eVar;
            if (Q == null || (view instanceof mw4)) {
                return;
            }
            h72 h72Var = chatAttachAlertPhotoLayout.S;
            try {
                if (h72Var.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && i == 0 && chatAttachAlertPhotoLayout.a1) {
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
                boolean z2 = h72Var.f;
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
                bw1 bw1Var = null;
                if (chatAttachAlertPhotoLayout.v1) {
                    if (i3 == 0) {
                        if (!(view instanceof oc0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.K0((oc0) view, null, 0L);
                        w22Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof ws6) {
                    final ws6 ws6Var = (ws6) allPhotosArray.get(i3);
                    if (!ws6Var.h()) {
                        chatAttachAlertPhotoLayout.y1 = ws6Var;
                        final int i4 = i3;
                        ws6Var.j(new Runnable() { // from class: k62
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                w22 w22Var2 = chatAttachAlertPhotoLayout2.d;
                                ws6 ws6Var2 = chatAttachAlertPhotoLayout2.y1;
                                ws6 ws6Var3 = ws6Var;
                                if (ws6Var2 == ws6Var3) {
                                    chatAttachAlertPhotoLayout2.y1 = null;
                                    if (w22Var2.W0 || !w22Var2.isShowing() || w22Var2.H1 != chatAttachAlertPhotoLayout2 || PhotoViewer.r0().V0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != ws6Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.x1.f(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                q22 q22Var = w22Var.d3;
                if (q22Var != null && q22Var.z0() && (allPhotosArray.get(i3) instanceof ws6)) {
                    ws6 ws6Var2 = (ws6) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (ws6Var2 != null) {
                        chatAttachAlertPhotoLayout.e0(ws6Var2, -1);
                    }
                    w22Var.C();
                    w22Var.d3.u0(7, true, true, 0, 0, 0L, w22Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.K1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.r0().T1(null, Q, hvbVar);
                PhotoViewer.r0().U1(w22Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i5 = w22Var.W2;
                boolean z4 = w22Var.X2;
                r0.h = i5;
                r0.n = z4;
                if (w22Var.G0 && w22Var.H0) {
                    i2 = 11;
                    if (eVar instanceof bw1) {
                        bw1Var = (bw1) eVar;
                    }
                } else if (w22Var.Z1 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof bw1) {
                        bw1Var = (bw1) eVar;
                    } else if (!w22Var.X0) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!w22Var.d3.x()) {
                    pl.v1(Q.getFragmentView().findFocus());
                    w22Var.j(w22Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof ws6) {
                        ((ws6) obj).a = w22Var.j0().getText();
                    }
                    if (obj instanceof at6) {
                        ((at6) obj).I = w22Var.j0().getText();
                    }
                }
                if (w22Var.R0 != null) {
                    w22Var.R0.e = allPhotosArray.get(i3) instanceof ws6 ? ((ws6) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof ws6) && ((ws6) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof ws6) && chatAttachAlertPhotoLayout.m0((ws6) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.I0(i3, false);
                }
                pl.f3(new l62(chatAttachAlertPhotoLayout, i2, Q, allPhotosArray, i3, bw1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // qec
    public final void j(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        d2b d2bVar = (d2b) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(d2bVar.a).sendRequest(gettmppassword, new xza(d2bVar, twoStepVerificationActivity, this.b, (byte) 0));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z = this.b;
                TLRPC.UserFull Y1 = eVar.getMessagesController().Y1(user.id);
                psc.m(user, z, Y1 != null && Y1.video_calls_available, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                break;
            case 1:
                t51 t51Var = (t51) this.c;
                (!this.b ? t51Var.k : t51Var.j).remove(Long.valueOf(((rfc) this.d).y));
                t51Var.e.run();
                break;
            case 2:
                ja1 ja1Var = (ja1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    ja1Var.getClass();
                    boolean z3 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z3;
                    ja1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new r91(b, ja1Var, z3));
                    ja1Var.x.clear();
                    ja1Var.y = false;
                    ja1Var.F = true;
                    ja1Var.w.setVisibility(8);
                    ja1Var.c.g3.O(true);
                } else {
                    ja1Var.getMessagesController().X(new ArrayList(ja1Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                ja1Var.e0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                k78 k78Var = (k78) this.c;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.d;
                boolean z4 = this.b;
                k78Var.B1();
                k78Var.c1(tL_secureRequiredType, null, null, true, new b68(k78Var, (byte) 4), new e68(k78Var, (byte) 6), z4);
                break;
            case 4:
                ((nf1) this.c).a.o0((TLRPC.TL_username) this.d, this.b, true);
                break;
            case 6:
                gb2 gb2Var = (gb2) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                boolean z5 = this.b;
                ib2 ib2Var = gb2Var.a;
                ib2Var.F1(tL_username, z5, true);
                ib2Var.i3.b0();
                break;
            case 8:
                ri4 ri4Var = (ri4) this.c;
                ii4 ii4Var = (ii4) this.d;
                boolean z6 = this.b;
                short s = ii4Var.j;
                if (s > 0) {
                    ri4Var.E &= ~s;
                } else {
                    (z6 ? ri4Var.G : ri4Var.H).remove(Long.valueOf(ii4Var.h));
                }
                ri4Var.m0();
                ri4Var.C0();
                ri4Var.l0(true);
                if (z6) {
                    ri4Var.t0(1, false);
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
                    alertDialog$Builder.a.S = ag6.M0(2131745742, null);
                    alertDialog$Builder.a.U = ag6.M0(2131747877, "NoMailInstalled");
                    alertDialog$Builder.j(ag6.M0(2131747505, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (i4f.a() && ((Integer) task.getResult()).intValue() == 402) ? y17.s((Context) this.c, (Intent) this.d, this.b).continueWith(new qc((byte) 1), new zt3((byte) 21)) : task;
    }

    public /* synthetic */ jh(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ jh(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}

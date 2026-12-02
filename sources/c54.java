// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c54 implements OnCompleteListener, jb9, ed, sk3, dpa, wr2, kb9, nq5, wf6, nwb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c54(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // sk3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        String str = (String) this.b;
        dt3 dt3Var = (dt3) this.c;
        Context context = (Context) dn2Var.a(Context.class);
        String str2 = "";
        switch (dt3Var.a) {
            case 26:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 27:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 28:
                if (!context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                    if (!context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                        if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                                str2 = "embedded";
                                break;
                            }
                        } else {
                            str2 = CallAudioDevice.NAME_AUTO;
                            break;
                        }
                    } else {
                        str2 = "watch";
                        break;
                    }
                } else {
                    str2 = "tv";
                    break;
                }
                break;
            default:
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName != null) {
                    str2 = FirebaseCommonRegistrar.b(installerPackageName);
                    break;
                }
                break;
        }
        return new ka0(str, str2);
    }

    @Override // dpa
    public final void a(ng6 ng6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = ng6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        ag6 ag6Var = new ag6(2);
        ag6Var.G0(ng6Var.h);
        ag6Var.M0 = new u02((Object) iArr, z77.B0(ng6Var.h.k), (byte) 8);
        launchActivity.t0(ag6Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        r3 = r0.J;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r2.y = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (r3 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        r3 = "";
        r2.y = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        r0 = r2.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        r2.c = true;
        r0.setText(r3);
        r0 = r2.e;
        r0.setSelection(r0.getText().length());
        r2.c = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r2.d0();
        r2.a.g3.O(true);
        r2.Z(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0026, code lost:
    
        if (r2.E != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (android.text.TextUtils.isEmpty(r1 != null ? r1.J : null) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        r2.E = true;
        r0 = r0.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r0 == null) goto L15;
     */
    @Override // wf6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        zf6 zf6Var = (zf6) this.b;
        ag6 ag6Var = (ag6) this.c;
        zf6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(zf6Var.y)) {
            qf6 qf6Var = ag6Var.Q;
        }
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap i0;
        ag6 ag6Var = (ag6) this.b;
        vf6 vf6Var = (vf6) this.c;
        if (!z || z2 || vf6Var.e == null || (i0 = ag6Var.i0(vf6Var)) == null) {
            return;
        }
        vf6Var.e.a.a(xyd.a(i0));
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        ag6 ag6Var = (ag6) this.b;
        Context context = (Context) this.c;
        if (ag6Var.N0 == 2) {
            Object I = ag6Var.Q.I(i);
            if (I instanceof vf6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                a8 a8Var = new a8(0, ag6Var.getResourceProvider(), ag6Var.getParentActivity(), true, true);
                a8Var.setMinimumWidth(gl.M(200.0f));
                a8Var.j(ue6.M0(2131750426, null), R.drawable.filled_directions, null);
                a8Var.setOnClickListener(new wy5(ag6Var, (vf6) I, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                uf6 uf6Var = new uf6(ag6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                ag6Var.P0 = uf6Var;
                uf6Var.setOutsideTouchable(true);
                ag6Var.P0.setClippingEnabled(true);
                ag6Var.P0.setInputMethodMode(2);
                ag6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                ag6Var.P0.showAtLocation(view, 48, 0, iArr[1] - gl.M(52.0f));
                ag6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).e0((Context) this.c, view, i);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                break;
            case 22:
                nc4 nc4Var = (nc4) obj;
                xk6 xk6Var = ((ki6) obj2).a0;
                if (xk6Var.getParentActivity() != null) {
                    xk6Var.getParentActivity().startActivityForResult(nc4Var.h(), or7.d3);
                    break;
                }
                break;
            case 25:
                nc4 nc4Var2 = (nc4) obj;
                xk6 xk6Var2 = ((mj6) obj2).F;
                if (xk6Var2.getParentActivity() != null && !xk6Var2.getParentActivity().isFinishing()) {
                    xk6Var2.getParentActivity().startActivityForResult(nc4Var2.h(), or7.d3);
                    break;
                }
                break;
            default:
                wk6 wk6Var = (wk6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                hd hdVar = wk6Var.c0;
                if (hdVar != null) {
                    hdVar.dismiss();
                    wk6Var.c0 = null;
                }
                if (wk6Var.b0 == cancellationTokenSource) {
                    wk6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // sk3
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                fy4 fy4Var = (fy4) obj2;
                String str = (String) obj;
                fy4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((ui7) arrayList.get(i3)).a;
                    fy4Var.e.getSendMessagesHelper().q0(mca.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                yk3Var.finishFragment();
                jn0.h(j);
                break;
            default:
                p06 p06Var = (p06) obj2;
                yk3 yk3Var2 = (yk3) obj;
                g61 g61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = p06Var.g0;
                    g61 g61Var2 = new g61(((ui7) arrayList.get(i3)).a, 3);
                    arrayList2.add(g61Var2);
                    i3++;
                    g61Var = g61Var2;
                }
                p06Var.e0.h(p06Var.d0, p06Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, p06Var.d0);
                l06 l06Var = new l06(bundle, yk3Var2);
                l06Var.d = p06Var.g0;
                l06Var.Z();
                p06Var.h0.presentFragment(l06Var);
                gl.e3(new tj5(l06Var, g61Var, (byte) 15), 150L);
                break;
        }
        return true;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        ConferenceCall conferenceCall;
        int i2;
        byte b = this.a;
        hd hdVar2 = null;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = 0;
        b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                ij4 ij4Var = (ij4) obj2;
                lf7 lf7Var = (lf7) obj;
                FiltersSetupActivity filtersSetupActivity = ij4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    hd hdVar3 = new hd(3, null, filtersSetupActivity.getParentActivity());
                    hdVar3.j0 = false;
                    hdVar3.show();
                    hdVar2 = hdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = lf7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new qn0((Object) ij4Var, (Object) hdVar2, (Object) lf7Var, (byte) 25));
                break;
            case 5:
                jc5 jc5Var = (jc5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = jc5Var.j1;
                if (jc5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        yd2 yd2Var = jc5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = yd2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            yd2Var.B();
                            or7.f(yd2Var.C.a).k(or7.v2, Long.valueOf(yd2Var.c), Long.valueOf(yd2Var.b.id), Boolean.FALSE);
                        }
                        jc5Var.X0().k(0L, or7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    fg7.s1(k5Var.a).d0(jc5Var.U0(), user2);
                    jc5Var.X0().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    fg7.s1(k5Var.a).e0(jc5Var.U0(), null, chat, false, false);
                    jc5Var.X0().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 6:
                rf5 rf5Var = (rf5) obj2;
                rf5Var.y.f((TLRPC.User) obj);
                if (rf5Var.f.r.length() > 0) {
                    rf5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 7:
                rf5 rf5Var2 = (rf5) obj2;
                vh2 vh2Var = ((vh2[]) obj)[0];
                if (vh2Var != null && vh2Var.b()) {
                    b4 = 100;
                }
                rf5Var2.q0(b4);
                break;
            case 8:
                vh5 vh5Var = (vh5) obj2;
                ci5 a = ci5.a(vh5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                vh5Var.f.O(true);
                break;
            case 10:
                ((LanguageSelectActivity) obj2).j0((re6) obj);
                break;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((xk6) obj);
                break;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                ue6.D0().d(((re6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 17:
                o76 o76Var = (o76) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                o76Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = fg7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(o76Var.a).sendRequest(tL_channels_updateUsername, new x66(o76Var, b3), 64);
                }
                break;
            case 23:
                ((pi6) obj2).H.C1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 24:
                si6 si6Var = (si6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", si6Var.r);
                bundle.putString("requestPhone", si6Var.s);
                bundle.putString("phoneHash", si6Var.w);
                bundle.putString("phoneCode", si6Var.x);
                si6Var.E.J1(7, true, bundle, false);
                break;
            case 26:
                ((ak6) obj2).u((Context) obj);
                break;
            default:
                wk6 wk6Var = (wk6) obj2;
                ((boolean[]) obj)[0] = true;
                if (wk6Var.o()) {
                    hc hcVar = new hc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    wk6Var.b0 = cancellationTokenSource;
                    Context context = wk6Var.getContext();
                    i2 = ((e) wk6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    c96 c96Var = new c96(wk6Var, cancellationTokenSource, (byte) 24);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    m33 m33Var = new m33(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new ov3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = r11.d;
                    tL_auth_initFirebasePnvLogin.api_hash = r11.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        dgc h = dgc.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new cu2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new hc(b4), new al4(token, taskCompletionSource, runnableArr, m33Var, context, c96Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(hcVar, new c54(wk6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(hcVar, new rk6(wk6Var)).addOnFailureListener(hcVar, new rk6(wk6Var));
                    break;
                }
                break;
        }
    }

    @Override // nwb
    public final void run() {
        vp6 vp6Var = (vp6) this.b;
        vp6Var.T.set(vp6Var.A((jl4) this.c, vp6Var.N, 0));
    }

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}

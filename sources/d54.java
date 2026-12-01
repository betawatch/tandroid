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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d54 implements OnCompleteListener, ib9, ed, sk3, cpa, wr2, jb9, oq5, xf6, lwb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d54(Object obj, Object obj2, byte b) {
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
        et3 et3Var = (et3) this.c;
        Context context = (Context) dn2Var.a(Context.class);
        String str2 = "";
        switch (et3Var.a) {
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

    @Override // cpa
    public final void a(og6 og6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = og6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        bg6 bg6Var = new bg6(2);
        bg6Var.F0(og6Var.h);
        bg6Var.M0 = new u02((Object) iArr, a87.B0(og6Var.h.k), (byte) 8);
        launchActivity.t0(bg6Var);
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
    
        r2.c0();
        r2.a.g3.O(true);
        r2.Y(true);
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
    @Override // xf6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ag6 ag6Var = (ag6) this.b;
        bg6 bg6Var = (bg6) this.c;
        ag6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(ag6Var.y)) {
            rf6 rf6Var = bg6Var.Q;
        }
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap h0;
        bg6 bg6Var = (bg6) this.b;
        wf6 wf6Var = (wf6) this.c;
        if (!z || z2 || wf6Var.e == null || (h0 = bg6Var.h0(wf6Var)) == null) {
            return;
        }
        wf6Var.e.a.a(wyd.a(h0));
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        bg6 bg6Var = (bg6) this.b;
        Context context = (Context) this.c;
        if (bg6Var.N0 == 2) {
            Object I = bg6Var.Q.I(i);
            if (I instanceof wf6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                a8 a8Var = new a8(0, bg6Var.getResourceProvider(), bg6Var.getParentActivity(), true, true);
                a8Var.setMinimumWidth(gl.M(200.0f));
                a8Var.j(ve6.M0(2131750426, null), R.drawable.filled_directions, null);
                a8Var.setOnClickListener(new xy5(bg6Var, (wf6) I, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                vf6 vf6Var = new vf6(bg6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                bg6Var.P0 = vf6Var;
                vf6Var.setOutsideTouchable(true);
                bg6Var.P0.setClippingEnabled(true);
                bg6Var.P0.setInputMethodMode(2);
                bg6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                bg6Var.P0.showAtLocation(view, 48, 0, iArr[1] - gl.M(52.0f));
                bg6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    @Override // ib9
    public final void h(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).d0((Context) this.c, view, i);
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
                oc4 oc4Var = (oc4) obj;
                yk6 yk6Var = ((li6) obj2).a0;
                if (yk6Var.getParentActivity() != null) {
                    yk6Var.getParentActivity().startActivityForResult(oc4Var.h(), nr7.d3);
                    break;
                }
                break;
            case 25:
                oc4 oc4Var2 = (oc4) obj;
                yk6 yk6Var2 = ((nj6) obj2).F;
                if (yk6Var2.getParentActivity() != null && !yk6Var2.getParentActivity().isFinishing()) {
                    yk6Var2.getParentActivity().startActivityForResult(oc4Var2.h(), nr7.d3);
                    break;
                }
                break;
            default:
                xk6 xk6Var = (xk6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                hd hdVar = xk6Var.c0;
                if (hdVar != null) {
                    hdVar.dismiss();
                    xk6Var.c0 = null;
                }
                if (xk6Var.b0 == cancellationTokenSource) {
                    xk6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // sk3
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                gy4 gy4Var = (gy4) obj2;
                String str = (String) obj;
                gy4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((ui7) arrayList.get(i3)).a;
                    gy4Var.e.getSendMessagesHelper().q0(lca.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                yk3Var.finishFragment();
                jn0.h(j);
                break;
            default:
                q06 q06Var = (q06) obj2;
                yk3 yk3Var2 = (yk3) obj;
                g61 g61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = q06Var.g0;
                    g61 g61Var2 = new g61(((ui7) arrayList.get(i3)).a, 3);
                    arrayList2.add(g61Var2);
                    i3++;
                    g61Var = g61Var2;
                }
                q06Var.e0.h(q06Var.d0, q06Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, q06Var.d0);
                m06 m06Var = new m06(bundle, yk3Var2);
                m06Var.d = q06Var.g0;
                m06Var.Y();
                q06Var.h0.presentFragment(m06Var);
                gl.e3(new uj5(m06Var, g61Var, (byte) 15), 150L);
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
                jj4 jj4Var = (jj4) obj2;
                lf7 lf7Var = (lf7) obj;
                FiltersSetupActivity filtersSetupActivity = jj4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    hd hdVar3 = new hd(3, null, filtersSetupActivity.getParentActivity());
                    hdVar3.j0 = false;
                    hdVar3.show();
                    hdVar2 = hdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = lf7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new qn0((Object) jj4Var, (Object) hdVar2, (Object) lf7Var, (byte) 25));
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
                            nr7.f(yd2Var.C.a).k(nr7.v2, Long.valueOf(yd2Var.c), Long.valueOf(yd2Var.b.id), Boolean.FALSE);
                        }
                        jc5Var.X0().k(0L, nr7.m1, user, null, null, null);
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
                sf5 sf5Var = (sf5) obj2;
                sf5Var.y.f((TLRPC.User) obj);
                if (sf5Var.f.r.length() > 0) {
                    sf5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 7:
                sf5 sf5Var2 = (sf5) obj2;
                vh2 vh2Var = ((vh2[]) obj)[0];
                if (vh2Var != null && vh2Var.b()) {
                    b4 = 100;
                }
                sf5Var2.p0(b4);
                break;
            case 8:
                wh5 wh5Var = (wh5) obj2;
                di5 a = di5.a(wh5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                wh5Var.f.O(true);
                break;
            case 10:
                ((LanguageSelectActivity) obj2).i0((se6) obj);
                break;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((yk6) obj);
                break;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                ve6.D0().d(((se6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 17:
                p76 p76Var = (p76) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                p76Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = fg7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(p76Var.a).sendRequest(tL_channels_updateUsername, new y66(p76Var, b3), 64);
                }
                break;
            case 23:
                ((qi6) obj2).H.B1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 24:
                ti6 ti6Var = (ti6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", ti6Var.r);
                bundle.putString("requestPhone", ti6Var.s);
                bundle.putString("phoneHash", ti6Var.w);
                bundle.putString("phoneCode", ti6Var.x);
                ti6Var.E.I1(7, true, bundle, false);
                break;
            case 26:
                ((bk6) obj2).u((Context) obj);
                break;
            default:
                xk6 xk6Var = (xk6) obj2;
                ((boolean[]) obj)[0] = true;
                if (xk6Var.o()) {
                    hc hcVar = new hc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    xk6Var.b0 = cancellationTokenSource;
                    Context context = xk6Var.getContext();
                    i2 = ((e) xk6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    d96 d96Var = new d96(xk6Var, cancellationTokenSource, (byte) 24);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    m33 m33Var = new m33(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new pv3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = r11.d;
                    tL_auth_initFirebasePnvLogin.api_hash = r11.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        bgc h = bgc.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new cu2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new hc(b4), new al4(token, taskCompletionSource, runnableArr, m33Var, context, d96Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(hcVar, new d54(xk6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(hcVar, new sk6(xk6Var)).addOnFailureListener(hcVar, new sk6(xk6Var));
                    break;
                }
                break;
        }
    }

    @Override // lwb
    public final void run() {
        wp6 wp6Var = (wp6) this.b;
        wp6Var.T.set(wp6Var.A((jl4) this.c, wp6Var.N, 0));
    }

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }
}

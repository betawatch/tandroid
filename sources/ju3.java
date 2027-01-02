// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju3 implements te, q79, OnCompleteListener, p79, zo5, xj3, vha, eq2, me6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ju3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        String str = (String) this.b;
        zi4 zi4Var = (zi4) this.c;
        Context context = (Context) ll2Var.b(Context.class);
        String str2 = "";
        switch (zi4Var.a) {
            case 0:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 1:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 2:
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
        return new wb0(str, str2);
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // xj3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // vha
    public final void a(cf6 cf6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.I1;
        int i = cf6Var.h.K1;
        iArr[0] = i;
        launchActivity.P0(i);
        qe6 qe6Var = new qe6(2);
        qe6Var.O0(cf6Var.h);
        qe6Var.P0 = new tz1((Object) iArr, n57.E0(cf6Var.h.k), (byte) 8);
        launchActivity.u0(qe6Var);
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        r3 = r0.M;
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
    
        r2.j0();
        r2.a.j3.O(true);
        r2.e0(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0026, code lost:
    
        if (r2.H != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (android.text.TextUtils.isEmpty(r1 != null ? r1.M : null) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        r2.H = true;
        r0 = r0.T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r0 == null) goto L15;
     */
    @Override // me6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        pe6 pe6Var = (pe6) this.b;
        qe6 qe6Var = (qe6) this.c;
        pe6Var.x = fecVar.geo;
        String str = null;
        if (TextUtils.isEmpty(pe6Var.y)) {
            ie6 ie6Var = qe6Var.T;
        }
    }

    @Override // q79
    public final boolean f(int i, View view) {
        pn pnVar;
        byte b = this.a;
        byte b2 = 8;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                wy3 wy3Var = (wy3) obj2;
                Context context = (Context) obj;
                if (!(view instanceof qy3) || (pnVar = ((qy3) view).a) == null) {
                    break;
                } else {
                    c8 c8Var = new c8(wy3Var.getContext(), true, true);
                    c8Var.setItemHeight(48);
                    c8Var.setPadding(pm.M(26.0f), 0, pm.M(26.0f), 0);
                    c8Var.setText(md6.M0(2131751690, null));
                    c8Var.getTextView().setTextSize(1, 14.4f);
                    c8Var.getTextView().setTypeface(pm.o());
                    c8Var.setOnClickListener(new sf3(wy3Var, pnVar, b2));
                    LinearLayout linearLayout = new LinearLayout(context);
                    Drawable mutate = wy3Var.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                    fwe.x(linearLayout, mutate, eve.A8, wy3Var.K0, PorterDuff.Mode.MULTIPLY);
                    linearLayout.setBackground(mutate);
                    linearLayout.addView(c8Var);
                    o8 o8Var = new o8(linearLayout, -2, -2);
                    wy3Var.z1 = o8Var;
                    o8Var.setClippingEnabled(true);
                    wy3Var.z1.g();
                    wy3Var.z1.setInputMethodMode(2);
                    wy3Var.z1.setSoftInputMode(0);
                    wy3Var.z1.setOutsideTouchable(true);
                    wy3Var.z1.setAnimationStyle(R.style.PopupAnimation);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    wy3Var.z1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - pm.M(49.0f)), iArr[1] - pm.M(52.0f));
                    try {
                        view.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return true;
                    }
                }
            default:
                qe6 qe6Var = (qe6) obj2;
                Context context2 = (Context) obj;
                if (qe6Var.Q0 == 2) {
                    Object I = qe6Var.T.I(i);
                    if (I instanceof le6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                        c8 c8Var2 = new c8(0, qe6Var.getResourceProvider(), qe6Var.getParentActivity(), true, true);
                        c8Var2.setMinimumWidth(pm.M(200.0f));
                        c8Var2.k(md6.M0(2131750353, null), R.drawable.filled_directions, null);
                        c8Var2.setOnClickListener(new iv5(qe6Var, (le6) I, b2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        ke6 ke6Var = new ke6(qe6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        qe6Var.S0 = ke6Var;
                        ke6Var.setOutsideTouchable(true);
                        qe6Var.S0.setClippingEnabled(true);
                        qe6Var.S0.setInputMethodMode(2);
                        qe6Var.S0.setSoftInputMode(0);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        qe6Var.S0.showAtLocation(view, 48, 0, iArr2[1] - pm.M(52.0f));
                        qe6Var.S0.b();
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).k0((Context) this.c, view, i);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                break;
            default:
                mb4 mb4Var = (mb4) obj;
                pj6 pj6Var = ((zg6) obj2).d0;
                if (pj6Var.getParentActivity() != null) {
                    pj6Var.getParentActivity().startActivityForResult(mb4Var.h(), jq7.d3);
                    break;
                }
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        bf bfVar2 = null;
        byte b2 = 1;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((nu3) obj2).a(((yc) obj).getText().toString().trim());
                break;
            case 5:
                z71 z71Var = (z71) obj2;
                xc7 xc7Var = (xc7) obj;
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) z71Var.f;
                if (filtersSetupActivity.getParentActivity() != null) {
                    bf bfVar3 = new bf(3, null, filtersSetupActivity.getParentActivity());
                    bfVar3.m0 = false;
                    bfVar3.show();
                    bfVar2 = bfVar3;
                }
                lge lgeVar = new lge();
                lgeVar.id = xc7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(lgeVar, new to0((Object) z71Var, (Object) bfVar2, (Object) xc7Var, (byte) 25));
                break;
            case 8:
                vb5 vb5Var = (vb5) obj2;
                TLObject tLObject = (TLObject) obj;
                l5 l5Var = vb5Var.m1;
                if (!vb5Var.c1()) {
                    if (!(tLObject instanceof w8d)) {
                        jlb jlbVar = (jlb) tLObject;
                        rd7.w1(l5Var.a).f0(vb5Var.V0(), null, jlbVar, false, false);
                        vb5Var.Y0().k(0L, 32, jlbVar, null, null, null);
                        break;
                    } else {
                        w8d w8dVar = (w8d) tLObject;
                        rd7.w1(l5Var.a).e0(vb5Var.V0(), w8dVar);
                        vb5Var.Y0().k(0L, 32, w8dVar, null, null, null);
                        break;
                    }
                } else {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof w8d)) {
                        w8d w8dVar2 = (w8d) tLObject;
                        conferenceCall.kick(w8dVar2.id);
                        jc2 jc2Var = vb5Var.S2;
                        long j = w8dVar2.id;
                        ArrayList arrayList = jc2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            jc2Var.B();
                            jq7.f(jc2Var.C.a).k(jq7.x2, Long.valueOf(jc2Var.c), Long.valueOf(jc2Var.b.id), Boolean.FALSE);
                        }
                        vb5Var.Y0().k(0L, jq7.m1, w8dVar2, null, null, null);
                        break;
                    }
                }
                break;
            case 9:
                qe5 qe5Var = (qe5) obj2;
                qe5Var.y.g((w8d) obj);
                if (qe5Var.f.r.length() > 0) {
                    qe5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 10:
                qe5 qe5Var2 = (qe5) obj2;
                gg2 gg2Var = ((gg2[]) obj)[0];
                if (gg2Var != null && gg2Var.b()) {
                    i2 = 100;
                }
                qe5Var2.y0(i2);
                break;
            case 11:
                ng5 ng5Var = (ng5) obj2;
                ug5 a = ug5.a(ng5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                ng5Var.f.O(true);
                break;
            case 14:
                ((LanguageSelectActivity) obj2).k0((jd6) obj);
                break;
            case 16:
                String str = LaunchActivity.I1;
                ((LaunchActivity) obj2).u0((pj6) obj);
                break;
            case 17:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.I1;
                md6.D0().d(((jd6[]) obj)[0], true, false, launchActivity.S);
                launchActivity.z0(true);
                break;
            case 21:
                u56 u56Var = (u56) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                u56Var.dismiss();
                while (i2 < arrayList3.size()) {
                    g4e g4eVar = new g4e();
                    g4eVar.channel = rd7.k1((jlb) arrayList3.get(i2));
                    g4eVar.username = "";
                    ConnectionsManager.getInstance(u56Var.a).sendRequest(g4eVar, new f56(u56Var, b2), 64);
                    i2++;
                }
                break;
            case 28:
                ((eh6) obj2).K.S1((igd) ((TLObject) obj), false);
                break;
            default:
                ih6 ih6Var = (ih6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((pgd) obj).email_pattern);
                bundle.putString("password", ih6Var.r);
                bundle.putString("requestPhone", ih6Var.s);
                bundle.putString("phoneHash", ih6Var.w);
                bundle.putString("phoneCode", ih6Var.x);
                ih6Var.H.a2(7, true, bundle, false);
                break;
        }
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ex4 ex4Var = (ex4) obj2;
                String str = (String) obj;
                ex4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((gg7) arrayList.get(i3)).a;
                    ex4Var.e.getSendMessagesHelper().q0(s6a.f(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                dk3Var.finishFragment();
                q3h.h(j);
                break;
            default:
                yy5 yy5Var = (yy5) obj2;
                dk3 dk3Var2 = (dk3) obj;
                w61 w61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = yy5Var.j0;
                    w61 w61Var2 = new w61(((gg7) arrayList.get(i3)).a, 3);
                    arrayList2.add(w61Var2);
                    i3++;
                    w61Var = w61Var2;
                }
                yy5Var.h0.h(yy5Var.g0, yy5Var.j0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, yy5Var.g0);
                uy5 uy5Var = new uy5(bundle, dk3Var2);
                uy5Var.d = yy5Var.j0;
                uy5Var.e0();
                yy5Var.k0.presentFragment(uy5Var);
                pm.i3(new f65(uy5Var, w61Var, (byte) 28), 150L);
                break;
        }
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        n39 x;
        Bitmap p0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                zw4 zw4Var = (zw4) obj2;
                n92 n92Var = (n92) obj;
                if (z && (x = zw4Var.e.x()) != null) {
                    n57 n57Var = zw4Var.i;
                    byte b2 = 0;
                    if (n57Var != null && !n57Var.o1) {
                        n57Var.o1 = true;
                        x.J(0, false, false);
                        pm.h3(new yw4(x, b2));
                        if (n57Var.n1 || zw4Var.i0) {
                            n57Var.n1 = false;
                            zw4Var.i0 = false;
                            try {
                                n92Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (n92Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) n92Var.getContext()).z0.c(false);
                            }
                            ml1 delegate = n92Var.getDelegate();
                            hbd hbdVar = zw4Var.h0;
                            if (hbdVar != null && delegate != null) {
                                delegate.n(n92Var, zw4Var.g0, hbdVar);
                                break;
                            }
                        }
                    } else if (x.e0 < 1) {
                        x.stop();
                        x.J(x.e[0] - 1, false, false);
                        break;
                    }
                }
                break;
            default:
                qe6 qe6Var = (qe6) obj2;
                le6 le6Var = (le6) obj;
                if (z && !z2 && le6Var.e != null && (p0 = qe6Var.p0(le6Var)) != null) {
                    le6Var.e.a.a(g3h.a(p0));
                    break;
                }
                break;
        }
    }

    private final void e(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void b(int i, Drawable drawable) {
    }

    private final void c(int i, Drawable drawable) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}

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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv3 implements te, hb9, OnCompleteListener, gb9, xq5, dl3, rma, ar2, rg6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sv3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // dl3
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        a79 x;
        Bitmap p0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                ty4 ty4Var = (ty4) obj2;
                ha2 ha2Var = (ha2) obj;
                if (z && (x = ty4Var.e.x()) != null) {
                    z77 z77Var = ty4Var.i;
                    byte b2 = 0;
                    if (z77Var != null && !z77Var.o1) {
                        z77Var.o1 = true;
                        x.J(0, false, false);
                        pm.h3(new sy4(x, b2));
                        if (z77Var.n1 || ty4Var.i0) {
                            z77Var.n1 = false;
                            ty4Var.i0 = false;
                            try {
                                ha2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (ha2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) ha2Var.getContext()).z0.c(false);
                            }
                            tl1 delegate = ha2Var.getDelegate();
                            dbd dbdVar = ty4Var.h0;
                            if (dbdVar != null && delegate != null) {
                                delegate.F(ha2Var, ty4Var.g0, dbdVar);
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
                vg6 vg6Var = (vg6) obj2;
                qg6 qg6Var = (qg6) obj;
                if (z && !z2 && qg6Var.e != null && (p0 = vg6Var.p0(qg6Var)) != null) {
                    qg6Var.e.a.a(n3h.a(p0));
                    break;
                }
                break;
        }
    }

    @Override // rma
    public final void b(hh6 hh6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.I1;
        int i = hh6Var.h.K1;
        iArr[0] = i;
        launchActivity.P0(i);
        vg6 vg6Var = new vg6(2);
        vg6Var.O0(hh6Var.h);
        vg6Var.P0 = new g02((Object) iArr, z77.E0(hh6Var.h.k), (byte) 8);
        launchActivity.u0(vg6Var);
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
    
        r2.k0();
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
    @Override // rg6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        ug6 ug6Var = (ug6) this.b;
        vg6 vg6Var = (vg6) this.c;
        ug6Var.x = mfcVar.geo;
        String str = null;
        if (TextUtils.isEmpty(ug6Var.y)) {
            ng6 ng6Var = vg6Var.T;
        }
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).l0((Context) this.c, view, i);
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        pn pnVar;
        byte b = this.a;
        byte b2 = 8;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                l04 l04Var = (l04) obj2;
                Context context = (Context) obj;
                if (!(view instanceof f04) || (pnVar = ((f04) view).a) == null) {
                    break;
                } else {
                    c8 c8Var = new c8(l04Var.getContext(), true, true);
                    c8Var.setItemHeight(48);
                    c8Var.setPadding(pm.M(26.0f), 0, pm.M(26.0f), 0);
                    c8Var.setText(rf6.M0(2131751690, null));
                    c8Var.getTextView().setTextSize(1, 14.4f);
                    c8Var.getTextView().setTypeface(pm.o());
                    c8Var.setOnClickListener(new ug3(l04Var, pnVar, b2));
                    LinearLayout linearLayout = new LinearLayout(context);
                    Drawable mutate = l04Var.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                    bwe.x(linearLayout, mutate, ave.A8, l04Var.K0, PorterDuff.Mode.MULTIPLY);
                    linearLayout.setBackground(mutate);
                    linearLayout.addView(c8Var);
                    o8 o8Var = new o8(linearLayout, -2, -2);
                    l04Var.z1 = o8Var;
                    o8Var.setClippingEnabled(true);
                    l04Var.z1.g();
                    l04Var.z1.setInputMethodMode(2);
                    l04Var.z1.setSoftInputMode(0);
                    l04Var.z1.setOutsideTouchable(true);
                    l04Var.z1.setAnimationStyle(R.style.PopupAnimation);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    l04Var.z1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - pm.M(49.0f)), iArr[1] - pm.M(52.0f));
                    try {
                        view.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return true;
                    }
                }
            default:
                vg6 vg6Var = (vg6) obj2;
                Context context2 = (Context) obj;
                if (vg6Var.Q0 == 2) {
                    Object I = vg6Var.T.I(i);
                    if (I instanceof qg6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                        c8 c8Var2 = new c8(0, vg6Var.getResourceProvider(), vg6Var.getParentActivity(), true, true);
                        c8Var2.setMinimumWidth(pm.M(200.0f));
                        c8Var2.k(rf6.M0(2131750353, null), R.drawable.filled_directions, null);
                        c8Var2.setOnClickListener(new kx5(vg6Var, (qg6) I, b2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        pg6 pg6Var = new pg6(vg6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        vg6Var.S0 = pg6Var;
                        pg6Var.setOutsideTouchable(true);
                        vg6Var.S0.setClippingEnabled(true);
                        vg6Var.S0.setInputMethodMode(2);
                        vg6Var.S0.setSoftInputMode(0);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        vg6Var.S0.showAtLocation(view, 48, 0, iArr2[1] - pm.M(52.0f));
                        vg6Var.S0.b();
                        break;
                    }
                }
                break;
        }
        return false;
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
                fd4 fd4Var = (fd4) obj;
                tl6 tl6Var = ((ej6) obj2).d0;
                if (tl6Var.getParentActivity() != null) {
                    tl6Var.getParentActivity().startActivityForResult(fd4Var.h(), ws7.d3);
                    break;
                }
                break;
        }
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        String str = (String) this.b;
        tk4 tk4Var = (tk4) this.c;
        Context context = (Context) hm2Var.b(Context.class);
        String str2 = "";
        switch (tk4Var.a) {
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
        return new xb0(str, str2);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        bf bfVar2 = null;
        byte b2 = 1;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((wv3) obj2).a(((yc) obj).getText().toString().trim());
                break;
            case 5:
                rj4 rj4Var = (rj4) obj2;
                mf7 mf7Var = (mf7) obj;
                FiltersSetupActivity filtersSetupActivity = rj4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    bf bfVar3 = new bf(3, null, filtersSetupActivity.getParentActivity());
                    bfVar3.m0 = false;
                    bfVar3.show();
                    bfVar2 = bfVar3;
                }
                dge dgeVar = new dge();
                dgeVar.id = mf7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(dgeVar, new wo0((Object) rj4Var, (Object) bfVar2, (Object) mf7Var, (byte) 25));
                break;
            case 8:
                rd5 rd5Var = (rd5) obj2;
                TLObject tLObject = (TLObject) obj;
                l5 l5Var = rd5Var.m1;
                if (!rd5Var.c1()) {
                    if (!(tLObject instanceof s8d)) {
                        iqb iqbVar = (iqb) tLObject;
                        gg7.w1(l5Var.a).f0(rd5Var.V0(), null, iqbVar, false, false);
                        rd5Var.Y0().k(0L, 32, iqbVar, null, null, null);
                        break;
                    } else {
                        s8d s8dVar = (s8d) tLObject;
                        gg7.w1(l5Var.a).e0(rd5Var.V0(), s8dVar);
                        rd5Var.Y0().k(0L, 32, s8dVar, null, null, null);
                        break;
                    }
                } else {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof s8d)) {
                        s8d s8dVar2 = (s8d) tLObject;
                        conferenceCall.kick(s8dVar2.id);
                        ed2 ed2Var = rd5Var.S2;
                        long j = s8dVar2.id;
                        ArrayList arrayList = ed2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            ed2Var.B();
                            ws7.f(ed2Var.C.a).k(ws7.x2, Long.valueOf(ed2Var.c), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
                        }
                        rd5Var.Y0().k(0L, ws7.m1, s8dVar2, null, null, null);
                        break;
                    }
                }
                break;
            case 9:
                mg5 mg5Var = (mg5) obj2;
                mg5Var.y.e((s8d) obj);
                if (mg5Var.f.r.length() > 0) {
                    mg5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 10:
                mg5 mg5Var2 = (mg5) obj2;
                bh2 bh2Var = ((bh2[]) obj)[0];
                if (bh2Var != null && bh2Var.b()) {
                    i2 = 100;
                }
                mg5Var2.x0(i2);
                break;
            case 11:
                ji5 ji5Var = (ji5) obj2;
                qi5 a = qi5.a(ji5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                ji5Var.f.O(true);
                break;
            case 14:
                ((LanguageSelectActivity) obj2).l0((of6) obj);
                break;
            case 16:
                String str = LaunchActivity.I1;
                ((LaunchActivity) obj2).u0((tl6) obj);
                break;
            case 17:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.I1;
                rf6.D0().d(((of6[]) obj)[0], true, false, launchActivity.S);
                launchActivity.z0(true);
                break;
            case 21:
                z76 z76Var = (z76) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                z76Var.dismiss();
                while (i2 < arrayList3.size()) {
                    b4e b4eVar = new b4e();
                    b4eVar.channel = gg7.k1((iqb) arrayList3.get(i2));
                    b4eVar.username = "";
                    ConnectionsManager.getInstance(z76Var.a).sendRequest(b4eVar, new k76(z76Var, b2), 64);
                    i2++;
                }
                break;
            case 28:
                ((jj6) obj2).K.S1((fgd) ((TLObject) obj), false);
                break;
            default:
                nj6 nj6Var = (nj6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((mgd) obj).email_pattern);
                bundle.putString("password", nj6Var.r);
                bundle.putString("requestPhone", nj6Var.s);
                bundle.putString("phoneHash", nj6Var.w);
                bundle.putString("phoneCode", nj6Var.x);
                nj6Var.H.a2(7, true, bundle, false);
                break;
        }
    }

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                yy4 yy4Var = (yy4) obj2;
                String str = (String) obj;
                yy4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((vi7) arrayList.get(i3)).a;
                    yy4Var.e.getSendMessagesHelper().q0(fba.d(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                jl3Var.finishFragment();
                x3h.h(j);
                break;
            default:
                a16 a16Var = (a16) obj2;
                jl3 jl3Var2 = (jl3) obj;
                c71 c71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = a16Var.j0;
                    c71 c71Var2 = new c71(((vi7) arrayList.get(i3)).a, 3);
                    arrayList2.add(c71Var2);
                    i3++;
                    c71Var = c71Var2;
                }
                a16Var.h0.h(a16Var.g0, a16Var.j0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, a16Var.g0);
                w06 w06Var = new w06(bundle, jl3Var2);
                w06Var.d = a16Var.j0;
                w06Var.e0();
                a16Var.k0.presentFragment(w06Var);
                pm.i3(new b85(w06Var, c71Var, (byte) 28), 150L);
                break;
        }
        return true;
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        byte b = this.a;
        return false;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void a(int i, Drawable drawable) {
    }

    private final void d(int i, Drawable drawable) {
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}

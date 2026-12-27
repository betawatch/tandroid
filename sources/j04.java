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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j04 implements ve, eo9, OnCompleteListener, do9, tz5, tp3, o2b, ev2, tp6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j04(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // tp3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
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
    
        r2.l0();
        r2.a.j3.O(true);
        r2.h0(true);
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
    @Override // tp6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        wp6 wp6Var = (wp6) this.b;
        xp6 xp6Var = (xp6) this.c;
        wp6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(wp6Var.y)) {
            np6 np6Var = xp6Var.T;
        }
    }

    @Override // o2b
    public final void c(kq6 kq6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.I1;
        int i = kq6Var.h.K1;
        iArr[0] = i;
        launchActivity.P0(i);
        xp6 xp6Var = new xp6(2);
        xp6Var.O0(kq6Var.h);
        xp6Var.P0 = new e32((Object) iArr, vh7.E0(kq6Var.h.k), (byte) 8);
        launchActivity.u0(xp6Var);
    }

    @Override // do9
    public final void d(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).m0((Context) this.c, view, i);
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        ao aoVar;
        byte b = this.a;
        byte b2 = 9;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                i54 i54Var = (i54) obj2;
                Context context = (Context) obj;
                if (!(view instanceof b54) || (aoVar = ((b54) view).a) == null) {
                    break;
                } else {
                    c8 c8Var = new c8(i54Var.getContext(), true, true);
                    c8Var.setItemHeight(48);
                    c8Var.setPadding(an.M(26.0f), 0, an.M(26.0f), 0);
                    c8Var.setText(qo6.M0(2131751690, null));
                    c8Var.getTextView().setTextSize(1, 14.4f);
                    c8Var.getTextView().setTypeface(an.o());
                    c8Var.setOnClickListener(new qk3(i54Var, aoVar, b2));
                    LinearLayout linearLayout = new LinearLayout(context);
                    Drawable mutate = i54Var.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                    qsd.x(linearLayout, mutate, ord.A8, i54Var.K0, PorterDuff.Mode.MULTIPLY);
                    linearLayout.setBackground(mutate);
                    linearLayout.addView(c8Var);
                    o8 o8Var = new o8(linearLayout, -2, -2);
                    i54Var.z1 = o8Var;
                    o8Var.setClippingEnabled(true);
                    i54Var.z1.g();
                    i54Var.z1.setInputMethodMode(2);
                    i54Var.z1.setSoftInputMode(0);
                    i54Var.z1.setOutsideTouchable(true);
                    i54Var.z1.setAnimationStyle(R.style.PopupAnimation);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    i54Var.z1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - an.M(49.0f)), iArr[1] - an.M(52.0f));
                    try {
                        view.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return true;
                    }
                }
            default:
                xp6 xp6Var = (xp6) obj2;
                Context context2 = (Context) obj;
                if (xp6Var.Q0 == 2) {
                    Object I = xp6Var.T.I(i);
                    if (I instanceof sp6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                        c8 c8Var2 = new c8(0, xp6Var.getResourceProvider(), xp6Var.getParentActivity(), true, true);
                        c8Var2.setMinimumWidth(an.M(200.0f));
                        c8Var2.k(qo6.M0(2131750353, null), R.drawable.filled_directions, null);
                        c8Var2.setOnClickListener(new j46(xp6Var, (sp6) I, b2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        rp6 rp6Var = new rp6(xp6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        xp6Var.S0 = rp6Var;
                        rp6Var.setOutsideTouchable(true);
                        xp6Var.S0.setClippingEnabled(true);
                        xp6Var.S0.setInputMethodMode(2);
                        xp6Var.S0.setSoftInputMode(0);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        xp6Var.S0.showAtLocation(view, 48, 0, iArr2[1] - an.M(52.0f));
                        xp6Var.S0.b();
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        df dfVar2 = null;
        byte b2 = 1;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((n04) obj2).a(((ad) obj).getText().toString().trim());
                break;
            case 5:
                xp4 xp4Var = (xp4) obj2;
                qp7 qp7Var = (qp7) obj;
                FiltersSetupActivity filtersSetupActivity = xp4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    df dfVar3 = new df(3, null, filtersSetupActivity.getParentActivity());
                    dfVar3.m0 = false;
                    dfVar3.show();
                    dfVar2 = dfVar3;
                }
                hcd hcdVar = new hcd();
                hcdVar.id = qp7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(hcdVar, new aq0((Object) xp4Var, (Object) dfVar2, (Object) qp7Var, (byte) 25));
                break;
            case 8:
                pl5 pl5Var = (pl5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = pl5Var.m1;
                if (!pl5Var.c1()) {
                    if (!(tLObject instanceof TLRPC.User)) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        kq7.w1(k5Var.a).f0(pl5Var.V0(), null, chat, false, false);
                        pl5Var.Y0().k(0L, 32, chat, null, null, null);
                        break;
                    } else {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        kq7.w1(k5Var.a).e0(pl5Var.V0(), user);
                        pl5Var.Y0().k(0L, 32, user, null, null, null);
                        break;
                    }
                } else {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user2 = (TLRPC.User) tLObject;
                        conferenceCall.kick(user2.id);
                        wg2 wg2Var = pl5Var.S2;
                        long j = user2.id;
                        ArrayList arrayList = wg2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            wg2Var.B();
                            e38.f(wg2Var.C.a).k(e38.x2, Long.valueOf(wg2Var.c), Long.valueOf(wg2Var.b.id), Boolean.FALSE);
                        }
                        pl5Var.Y0().k(0L, e38.m1, user2, null, null, null);
                        break;
                    }
                }
                break;
            case 9:
                vo5 vo5Var = (vo5) obj2;
                vo5Var.y.g((TLRPC.User) obj);
                if (vo5Var.f.r.length() > 0) {
                    vo5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 10:
                vo5 vo5Var2 = (vo5) obj2;
                al2 al2Var = ((al2[]) obj)[0];
                if (al2Var != null && al2Var.b()) {
                    i2 = 100;
                }
                vo5Var2.y0(i2);
                break;
            case 11:
                yq5 yq5Var = (yq5) obj2;
                fr5 a = fr5.a(yq5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                yq5Var.f.O(true);
                break;
            case 14:
                ((LanguageSelectActivity) obj2).r0((no6) obj);
                break;
            case 16:
                String str = LaunchActivity.I1;
                ((LaunchActivity) obj2).u0((xu6) obj);
                break;
            case 17:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.I1;
                qo6.D0().d(((no6[]) obj)[0], true, false, launchActivity.S);
                launchActivity.z0(true);
                break;
            case 21:
                kh6 kh6Var = (kh6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                kh6Var.dismiss();
                while (i2 < arrayList3.size()) {
                    b0d b0dVar = new b0d();
                    b0dVar.channel = kq7.k1((TLRPC.Chat) arrayList3.get(i2));
                    b0dVar.username = "";
                    ConnectionsManager.getInstance(kh6Var.a).sendRequest(b0dVar, new tg6(kh6Var, b2), 64);
                    i2++;
                }
                break;
            case 27:
                ((os6) obj2).K.S1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            default:
                rs6 rs6Var = (rs6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((kic) obj).email_pattern);
                bundle.putString("password", rs6Var.r);
                bundle.putString("requestPhone", rs6Var.s);
                bundle.putString("phoneHash", rs6Var.w);
                bundle.putString("phoneCode", rs6Var.x);
                rs6Var.H.a2(7, true, bundle, false);
                break;
        }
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
            case 26:
                aj4 aj4Var = (aj4) obj;
                xu6 xu6Var = ((js6) obj2).d0;
                if (xu6Var.getParentActivity() != null) {
                    xu6Var.getParentActivity().startActivityForResult(aj4Var.h(), e38.d3);
                    break;
                }
                break;
            default:
                aj4 aj4Var2 = (aj4) obj;
                xu6 xu6Var2 = ((mt6) obj2).I;
                if (xu6Var2.getParentActivity() != null && !xu6Var2.getParentActivity().isFinishing()) {
                    xu6Var2.getParentActivity().startActivityForResult(aj4Var2.h(), e38.d3);
                    break;
                }
                break;
        }
    }

    @Override // tp3
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                o55 o55Var = (o55) obj2;
                String str = (String) obj;
                o55Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((zs7) arrayList.get(i3)).a;
                    o55Var.e.getSendMessagesHelper().q0(upa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                zp3Var.finishFragment();
                tp0.h(j);
                break;
            default:
                ha6 ha6Var = (ha6) obj2;
                zp3 zp3Var2 = (zp3) obj;
                r81 r81Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = ha6Var.j0;
                    r81 r81Var2 = new r81(((zs7) arrayList.get(i3)).a, 3);
                    arrayList2.add(r81Var2);
                    i3++;
                    r81Var = r81Var2;
                }
                ha6Var.h0.h(ha6Var.g0, ha6Var.j0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, ha6Var.g0);
                da6 da6Var = new da6(bundle, zp3Var2);
                da6Var.d = ha6Var.j0;
                da6Var.h0();
                ha6Var.k0.presentFragment(da6Var);
                an.i3(new xe5(da6Var, r81Var, (byte) 28), 150L);
                break;
        }
        return true;
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // tp3
    public final boolean w(zp3 zp3Var) {
        byte b = this.a;
        return false;
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        String str = (String) this.b;
        ar4 ar4Var = (ar4) this.c;
        Context context = (Context) jq2Var.a(Context.class);
        String str2 = "";
        switch (ar4Var.a) {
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
        return new sc0(str, str2);
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qj9 x;
        Bitmap q0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                j55 j55Var = (j55) obj2;
                rd2 rd2Var = (rd2) obj;
                if (z && (x = j55Var.e.x()) != null) {
                    vh7 vh7Var = j55Var.i;
                    byte b2 = 0;
                    if (vh7Var != null && !vh7Var.o1) {
                        vh7Var.o1 = true;
                        x.J(0, false, false);
                        an.h3(new i55(x, b2));
                        if (vh7Var.n1 || j55Var.i0) {
                            vh7Var.n1 = false;
                            j55Var.i0 = false;
                            try {
                                rd2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (rd2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) rd2Var.getContext()).z0.c(false);
                            }
                            wn1 delegate = rd2Var.getDelegate();
                            TLRPC.VideoSize videoSize = j55Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.A0(rd2Var, j55Var.g0, videoSize);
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
                xp6 xp6Var = (xp6) obj2;
                sp6 sp6Var = (sp6) obj;
                if (z && !z2 && sp6Var.e != null && (q0 = xp6Var.q0(sp6Var)) != null) {
                    sp6Var.e.a.a(z0g.a(q0));
                    break;
                }
                break;
        }
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void a(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}

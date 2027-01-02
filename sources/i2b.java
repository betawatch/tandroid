// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class i2b extends ny0 implements fq7 {
    public k09 A1;
    public final AnimatorSet[] B1;
    public final View[] C1;
    public nia D1;
    public final e E1;
    public b22 F1;
    public final Activity G1;
    public int H1;
    public int I1;
    public boolean J1;
    public boolean K1;
    public jpd L1;
    public dsb M1;
    public o6a N1;
    public a5c O1;
    public ArrayList P1;
    public final ArrayList Q1;
    public ArrayList R1;
    public HashMap S1;
    public final String T1;
    public final f2b U1;
    public g2b V1;
    public xy W1;
    public int X1;
    public int Y1;
    public boolean Z1;
    public boolean a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public final sq e2;
    public final cla f2;
    public y9a g2;
    public String h2;
    public int i2;
    public boolean j2;
    public Pattern k1;
    public String k2;
    public b78 l1;
    public Runnable l2;
    public e2b m1;
    public ArrayList m2;
    public zv5 n1;
    public int n2;
    public dsb o1;
    public int o2;
    public x76 p1;
    public t7 q1;
    public c8 r1;
    public xo s1;
    public xm8 t1;
    public FrameLayout u1;
    public FrameLayout v1;
    public TextView w1;
    public View x1;
    public vf0 y1;
    public TextView z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2b(Context context, Object obj, TLObject tLObject, ave aveVar) {
        super(1, aveVar, context, false);
        byte b = 0;
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new sq((byte) 10);
        this.f2 = new cla(this, (byte) 3);
        this.K0 = aveVar;
        D();
        this.G1 = (Activity) context;
        o9e o9eVar = new o9e();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            q5c q5cVar = new q5c();
            h3c h3cVar = new h3c(b);
            q5cVar.id = h3cVar;
            h3cVar.id = photo.id;
            h3cVar.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            h3cVar.file_reference = bArr;
            if (bArr == null) {
                h3cVar.file_reference = new byte[0];
            }
            o9eVar.media = q5cVar;
        } else if (tLObject instanceof dsb) {
            dsb dsbVar = (dsb) tLObject;
            p5c p5cVar = new p5c();
            izb izbVar = new izb(b);
            p5cVar.id = izbVar;
            izbVar.id = dsbVar.id;
            izbVar.access_hash = dsbVar.access_hash;
            byte[] bArr2 = dsbVar.file_reference;
            izbVar.file_reference = bArr2;
            if (bArr2 == null) {
                izbVar.file_reference = new byte[0];
            }
            o9eVar.media = p5cVar;
        }
        sd8 sd8Var = (sd8) this;
        this.Y1 = ConnectionsManager.getInstance(this.a).sendRequest(o9eVar, new cv0((Object) sd8Var, obj, (Object) o9eVar, (Object) new fja(sd8Var, o9eVar, (byte) 11), (byte) 24));
        F0(context);
    }

    public static void C0(e eVar, jpd jpdVar, dsb dsbVar) {
        uzc uzcVar;
        if (eVar != null) {
            ku1 ku1Var = eVar instanceof ku1 ? (ku1) eVar : null;
            boolean z = (jpdVar == null || (uzcVar = jpdVar.set) == null || !uzcVar.creator) ? false : true;
            if (dsbVar == null || !dsbVar.mime_type.equals("image/webp")) {
                pm.i3(new fb7(eVar, (Object) jpdVar, (Object) dsbVar, (Object) ku1Var, z, (byte) 22), 300L);
                return;
            }
            ArrayList arrayList = new ArrayList();
            sc4.I(yhf.w0);
            File M = sc4.M(dsbVar, null, true, true);
            if (M == null || !M.exists()) {
                return;
            }
            pm.i3(new s5a(M, arrayList, eVar, ku1Var, dsbVar, z, jpdVar), 300L);
        }
    }

    public final void A0(TextView textView, String str, boolean z) {
        if (z) {
            textView.setText(md6.M0(2131748877, null));
            fwe.X(textView, eve.q6, this.K0);
            this.j2 = true;
            this.h2 = str;
            return;
        }
        y9a y9aVar = this.g2;
        if (y9aVar != null) {
            pm.r(y9aVar);
            this.g2 = null;
            this.h2 = null;
            if (this.i2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.i2, true);
            }
        }
        if (TextUtils.isEmpty(str)) {
            textView.setText(md6.M0(2131748879, null));
            fwe.X(textView, eve.k5, this.K0);
            return;
        }
        this.j2 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                textView.setText(md6.M0(2131748875, null));
                fwe.X(textView, eve.j7, this.K0);
                return;
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    textView.setText(md6.M0(2131748879, null));
                    fwe.X(textView, eve.j7, this.K0);
                    return;
                }
            }
        }
        if (str == null || str.length() < 5) {
            textView.setText(md6.M0(2131748873, null));
            fwe.X(textView, eve.j7, this.K0);
        } else {
            if (str.length() > 32) {
                textView.setText(md6.M0(2131748874, null));
                fwe.X(textView, eve.j7, this.K0);
                return;
            }
            textView.setText(md6.M0(2131748876, null));
            fwe.X(textView, eve.z6, this.K0);
            this.h2 = str;
            y9a y9aVar2 = new y9a((Object) this, (Object) str, (Object) textView, (byte) 28);
            this.g2 = y9aVar2;
            pm.i3(y9aVar2, 300L);
        }
    }

    public final void B0() {
        if (this.K1) {
            this.n1.h(null);
            this.K1 = false;
            this.e2.s(true);
            pm.e0(this.l1, new rn0((byte) 28));
            this.q1.postDelayed(new y1b(this, (byte) 0), 200L);
            this.s1.c(md6.M0(2131751144, null), true, true);
        }
    }

    public final void D0() {
        if (this.K1) {
            return;
        }
        this.n1.h(this.l1);
        byte b = 1;
        this.K1 = true;
        sq sqVar = this.e2;
        boolean z = false;
        sqVar.s(false);
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        ArrayList arrayList = (ArrayList) sqVar.d;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 6; i++) {
                arrayList.add(valueOf);
                ((ArrayList) sqVar.e).add(valueOf);
                ((ArrayList) sqVar.f).add(valueOf);
            }
        }
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            long nextFloat = (long) (Utilities.b.nextFloat() * 300.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, -2.0f, 0.0f, 2.0f, 0.0f);
            ofFloat.addUpdateListener(new h2b(sqVar, i2, (byte) 3));
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setCurrentPlayTime(nextFloat);
            ofFloat.setDuration(300L);
            ofFloat.start();
            float M = pm.M(0.5f);
            boolean z2 = z;
            float f2 = f;
            float[] fArr = new float[5];
            fArr[z2 ? 1 : 0] = f2;
            fArr[1] = M;
            fArr[2] = f2;
            fArr[3] = -M;
            fArr[4] = f2;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr);
            ofFloat2.addUpdateListener(new h2b(sqVar, i2, (byte) 4));
            ofFloat2.setRepeatCount(-1);
            ofFloat2.setRepeatMode(1);
            ofFloat2.setInterpolator(new LinearInterpolator());
            ofFloat2.setCurrentPlayTime(nextFloat);
            ofFloat2.setDuration(360L);
            ofFloat2.start();
            float[] fArr2 = new float[4];
            fArr2[z2 ? 1 : 0] = f2;
            fArr2[1] = M;
            fArr2[2] = f2 - M;
            fArr2[3] = f2;
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
            ofFloat3.addUpdateListener(new h2b(sqVar, i2, (byte) 5));
            ofFloat3.setRepeatCount(-1);
            ofFloat3.setRepeatMode(1);
            ofFloat3.setInterpolator(new LinearInterpolator());
            ofFloat3.setCurrentPlayTime(nextFloat);
            ofFloat3.setDuration(300L);
            ofFloat3.start();
            ((ArrayList) sqVar.a).add(ofFloat);
            ((ArrayList) sqVar.b).add(ofFloat2);
            ((ArrayList) sqVar.c).add(ofFloat3);
            i2++;
            z = z2 ? 1 : 0;
            f = f2;
        }
        pm.e0(this.l1, new rn0((byte) 29));
        this.q1.postDelayed(new y1b(this, b), 200L);
        this.s1.c(md6.M0(2131751277, null), true, true);
    }

    public final void E0() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new qna(this, (byte) 5));
        animatorSet.start();
    }

    public final void F0(Context context) {
        a2b a2bVar = new a2b(this, context);
        this.b = a2bVar;
        a2bVar.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i = this.v0;
        viewGroup.setPadding(i, 0, i, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M(48.0f);
        View view = new View(context);
        View[] viewArr = this.C1;
        viewArr[0] = view;
        int i2 = eve.P5;
        fwe.h(i2, this.K0, view);
        viewArr[0].setAlpha(0.0f);
        viewArr[0].setVisibility(4);
        viewArr[0].setTag(1);
        this.b.addView(viewArr[0], layoutParams);
        b78 b78Var = new b78((byte) 9, context, this);
        this.l1 = b78Var;
        b78Var.setTag(14);
        b78 b78Var2 = this.l1;
        getContext();
        b22 b22Var = new b22(this);
        this.F1 = b22Var;
        b78Var2.setLayoutManager(b22Var);
        this.F1.O = new rv(this, (byte) 22);
        this.n1 = new zv5(new b2b(this));
        b78 b78Var3 = this.l1;
        e2b e2bVar = new e2b(this, context);
        this.m1 = e2bVar;
        b78Var3.setAdapter(e2bVar);
        this.l1.setVerticalScrollBarEnabled(false);
        byte b = 15;
        this.l1.i(new ah3(b));
        this.l1.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        this.l1.setClipToPadding(false);
        this.l1.setEnabled(true);
        fwe.H(this.l1, eve.u5, this.K0);
        this.l1.setOnTouchListener(new d7(this, b));
        this.l1.setOnScrollListener(new uha(this, (byte) 8));
        k09 k09Var = new k09(this, (byte) 19);
        this.A1 = k09Var;
        this.l1.setOnItemClickListener(k09Var);
        this.b.addView(this.l1, f2i.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 48.0f));
        nia niaVar = new nia((byte) 5, context, this);
        this.D1 = niaVar;
        this.b.addView(niaVar, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.l1.setEmptyView(this.D1);
        this.D1.setOnTouchListener(new a42((byte) 22));
        x76 x76Var = new x76(context, null);
        this.p1 = x76Var;
        x76Var.setLines(1);
        this.p1.setSingleLine(true);
        fwe.X(this.p1, eve.d5, this.K0);
        this.p1.setTextSize(1, 20.0f);
        fwe.G(this.p1, eve.e5, this.K0);
        this.p1.setEllipsize(TextUtils.TruncateAt.END);
        this.p1.setPadding(pm.M(18.0f), pm.M(6.0f), pm.M(18.0f), pm.M(6.0f));
        this.p1.setGravity(16);
        this.p1.setTypeface(pm.o());
        this.b.addView(this.p1, f2i.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        t7 t7Var = new t7(context, null, 0, eve.u0(eve.sj, this.K0), false, this.K0);
        this.q1 = t7Var;
        t7Var.setLongClickEnabled(false);
        this.q1.setSubMenuOpenSide(2);
        this.q1.setIcon(R.drawable.ic_ab_other);
        t7 t7Var2 = this.q1;
        int i3 = eve.wj;
        fwe.R(t7Var2, eve.d0(eve.u0(i3, this.K0), 1, -1), null, fwe.M(i3), this.K0);
        this.b.addView(this.q1, f2i.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        this.q1.e(1, R.drawable.msg_share, md6.M0(2131744229, null));
        this.q1.e(2, R.drawable.msg_link, md6.M0(2131751685, null));
        this.q1.setOnClickListener(new w1b(this, (byte) 1));
        this.q1.setDelegate(new x1b(this));
        this.q1.setContentDescription(md6.M0(2131754834, null));
        this.q1.setVisibility(this.O1 != null ? 0 : 8);
        this.D1.addView(new RadialProgressView(context, null), f2i.e(-2, -2, 17));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, pm.i1(), 83);
        layoutParams2.bottomMargin = pm.M(48.0f);
        View view2 = new View(context);
        viewArr[1] = view2;
        fwe.h(i2, this.K0, view2);
        this.b.addView(viewArr[1], layoutParams2);
        xo xoVar = new xo(context, false, false, false);
        this.s1 = xoVar;
        int i4 = eve.b5;
        int u0 = eve.u0(i4, this.K0);
        int i5 = eve.c6;
        km9 e0 = eve.e0(u0, eve.u0(i5, this.K0));
        bwe M = fwe.M(i4);
        bwe M2 = fwe.M(i5);
        ave aveVar = this.K0;
        xoVar.setBackground(e0);
        fwe.j(xoVar, e0, M, M2, aveVar);
        xo xoVar2 = this.s1;
        int i6 = eve.h5;
        this.d2 = i6;
        fwe.U(xoVar2, i6, this.K0);
        this.s1.setTextSize(pm.M(14.0f));
        this.s1.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        this.s1.setTypeface(pm.o());
        this.s1.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        this.u1 = frameLayout;
        frameLayout.addView(this.s1, f2i.c(48.0f, -1));
        this.b.addView(this.u1, f2i.e(-1, -2, 83));
        xm8 xm8Var = new xm8(pm.M(24.0f), this.K0, context, false);
        this.t1 = xm8Var;
        xm8Var.setIcon(R.raw.unlock_icon);
        this.t1.setVisibility(4);
        this.b.addView(this.t1, f2i.d(-1, 48.0f, 87, 8.0f, 0.0f, 8.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v1 = frameLayout2;
        frameLayout2.setVisibility(8);
        this.v1.setSoundEffectsEnabled(false);
        this.b.addView(this.v1, f2i.c(-1.0f, -1));
        this.v1.setOnClickListener(new w1b(this, (byte) 2));
        vf0 vf0Var = new vf0(context);
        this.y1 = vf0Var;
        vf0Var.setAspectFit(true);
        this.y1.setLayerNum(7);
        this.v1.addView(this.y1);
        TextView textView = new TextView(context);
        this.z1 = textView;
        textView.setTextSize(1, 30.0f);
        this.z1.setGravity(85);
        this.v1.addView(this.z1);
        TextView textView2 = new TextView(context);
        this.w1 = textView2;
        textView2.setTextSize(1, 14.0f);
        fwe.X(this.w1, i6, this.K0);
        fwe.R(this.w1, eve.e0(eve.u0(i4, this.K0), eve.u0(i5, this.K0)), fwe.M(i4), fwe.M(i5), this.K0);
        this.w1.setGravity(17);
        this.w1.setPadding(pm.M(29.0f), 0, pm.M(29.0f), 0);
        this.w1.setTypeface(pm.o());
        this.v1.addView(this.w1, f2i.e(-1, 48, 83));
        this.w1.setOnClickListener(new w1b(this, (byte) 3));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, pm.i1(), 83);
        layoutParams3.bottomMargin = pm.M(48.0f);
        View view3 = new View(context);
        this.x1 = view3;
        fwe.h(i2, this.K0, view3);
        this.v1.addView(this.x1, layoutParams3);
        jq7.e().b(this, jq7.r4);
        if (this.Q1 != null) {
            jq7.f(this.a).b(this, jq7.W1);
            jq7.f(this.a).b(this, jq7.X1);
        }
        jq7.f(this.a).b(this, jq7.z0);
        P0();
        R0();
        O0();
        N0(false);
        this.m1.f();
    }

    public final boolean G0() {
        uzc uzcVar;
        jpd jpdVar = this.L1;
        if (jpdVar == null || (uzcVar = jpdVar.set) == null || !uzcVar.emojis) {
            return jpdVar == null && this.J1;
        }
        return true;
    }

    public final void H0() {
        String str;
        if (this.O1 != null) {
            ut6 e0 = ut6.e0(this.a);
            jpd jpdVar = this.L1;
            if (jpdVar == null && (str = this.O1.short_name) != null) {
                jpdVar = e0.r0(str);
                this.L1 = jpdVar;
            }
            jpd jpdVar2 = jpdVar;
            if (jpdVar == null) {
                jpdVar2 = e0.q0(this.O1.id);
                this.L1 = jpdVar2;
            }
            if (jpdVar2 == null) {
                lce lceVar = new lce();
                lceVar.stickerset = this.O1;
                ConnectionsManager.getInstance(this.a).sendRequest(lceVar, new fja(this, e0, (byte) 10));
            } else {
                if (this.m1 != null) {
                    R0();
                    P0();
                    this.m1.f();
                }
                O0();
                e0.t1(this.L1);
                z0();
            }
        }
        if (this.L1 != null) {
            this.a2 = !r0.set.masks;
        }
        z0();
    }

    public final void I0(o6a o6aVar) {
        int indexOf = this.R1.indexOf(o6aVar);
        if (indexOf >= 0) {
            this.R1.remove(indexOf);
            this.m1.s(indexOf);
            if (this.R1.isEmpty()) {
                dismiss();
            } else {
                P0();
            }
        }
    }

    public final void J0(int i, boolean z) {
        if (this.P1 == null) {
            View[] viewArr = this.C1;
            if (z) {
                if (viewArr[i].getTag() == null) {
                    return;
                }
            } else if (viewArr[i].getTag() != null) {
                return;
            }
            viewArr[i].setTag(z ? null : 1);
            if (z) {
                viewArr[i].setVisibility(0);
            }
            AnimatorSet[] animatorSetArr = this.B1;
            AnimatorSet animatorSet = animatorSetArr[i];
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[i] = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(viewArr[i], (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            animatorSetArr[i].setDuration(150L);
            animatorSetArr[i].addListener(new z5(this, i, z));
            animatorSetArr[i].start();
        }
    }

    public final void K0(View.OnClickListener onClickListener, String str, int i) {
        L0(onClickListener, str, i, -1, -1);
    }

    public final void L0(View.OnClickListener onClickListener, String str, int i, int i2, int i3) {
        if (i >= 0) {
            xo xoVar = this.s1;
            this.d2 = i;
            fwe.U(xoVar, i, this.K0);
        }
        this.s1.c(str, false, true);
        this.s1.setOnClickListener(onClickListener);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.s1.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.C1[1].getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.l1.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.D1.getLayoutParams();
        if (onClickListener == null) {
            this.s1.setAlpha(0.0f);
        } else if (i2 < 0 || i3 < 0) {
            xo xoVar2 = this.s1;
            int i4 = eve.b5;
            int u0 = eve.u0(i4, this.K0);
            int i5 = eve.k7;
            fwe.R(xoVar2, eve.e0(u0, eve.q1(0.1f, eve.u0(i5, this.K0))), fwe.M(i4), fwe.K(0.1f, i5), this.K0);
            this.u1.setBackgroundColor(0);
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            int M = pm.M(48.0f);
            marginLayoutParams2.bottomMargin = M;
            marginLayoutParams3.bottomMargin = M;
            marginLayoutParams4.bottomMargin = M;
            if (this.s1.getAlpha() < 1.0f) {
                qm8.u(this.s1.animate().alpha(1.0f), q33.h, 240L);
            }
        } else {
            xo xoVar3 = this.s1;
            int M2 = pm.M(24.0f);
            int u02 = eve.u0(i2, this.K0);
            int u03 = eve.u0(i3, this.K0);
            fwe.R(xoVar3, eve.h0(M2, M2, M2, M2, u02, u03, u03), fwe.M(i2), fwe.M(i3), this.K0);
            fwe.h(eve.b5, this.K0, this.u1);
            int M3 = pm.M(8.0f);
            marginLayoutParams.bottomMargin = M3;
            marginLayoutParams.rightMargin = M3;
            marginLayoutParams.topMargin = M3;
            marginLayoutParams.leftMargin = M3;
            int M4 = pm.M(64.0f);
            marginLayoutParams2.bottomMargin = M4;
            marginLayoutParams3.bottomMargin = M4;
            marginLayoutParams4.bottomMargin = M4;
            if (this.s1.getAlpha() < 1.0f) {
                qm8.u(this.s1.animate().alpha(1.0f), q33.h, 240L);
            }
        }
        this.b.requestLayout();
    }

    public final void M0(int i) {
        this.X1 = i;
        if (this.P1 == null) {
            float f = i;
            this.p1.setTranslationY(f);
            if (this.Q1 == null) {
                this.q1.setTranslationY(f);
            }
            this.C1[0].setTranslationY(f);
        }
        this.b.invalidate();
    }

    public final void N0(boolean z) {
        this.m1.getClass();
        this.p1.setHighlightColor(eve.u0(eve.f5, this.K0));
        this.v1.setBackgroundColor(eve.u0(eve.b5, this.K0) & (-536870913));
        this.q1.setIconColor(eve.u0(eve.sj, this.K0));
        this.q1.P(eve.u0(eve.y8, this.K0), false);
        this.q1.P(eve.u0(eve.z8, this.K0), true);
        this.q1.setPopupItemsSelectorColor(eve.u0(eve.C5, this.K0));
        this.q1.J(eve.u0(eve.A8, this.K0));
        if (this.r1 != null) {
            int u0 = eve.u0(eve.k7, this.K0);
            this.r1.d(u0, u0);
            this.r1.setSelectorColor(eve.q1(0.1f, u0));
            if (this.r1.getRightIcon() != null && u0 != this.n2) {
                this.n2 = u0;
                this.r1.getRightIcon().setColorFilter(u0);
            }
        }
        if (z) {
            if (eve.g1() && this.m2 == null) {
                ArrayList O = O();
                this.m2 = O;
                int size = O.size();
                for (int i = 0; i < size; i++) {
                    ((hwe) this.m2.get(i)).g = null;
                }
            }
            int size2 = this.m2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                hwe hweVar = (hwe) this.m2.get(i2);
                hweVar.e(eve.u0(hweVar.e, this.K0), false, false);
            }
        }
        if (eve.g1() || this.m2 == null) {
            return;
        }
        this.m2 = null;
    }

    @Override // ny0
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        p20 p20Var = new p20(this, (byte) 20);
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.t0};
        int i = eve.b5;
        arrayList.add(new hwe(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (gwe) null, i));
        arrayList.add(new hwe(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.rj));
        if (this.m1.r.P1 != null) {
            f94.a(arrayList, p20Var);
        }
        arrayList.add(new hwe(this.q1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.wj));
        arrayList.add(new hwe(this.s1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        xo xoVar = this.s1;
        int i2 = eve.c6;
        arrayList.add(new hwe(xoVar, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.s1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, this.d2));
        arrayList.add(new hwe(this.w1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.w1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        return arrayList;
    }

    public final void O0() {
        if (this.b == null || yhf.h(this.a).p()) {
            return;
        }
        n57.i4(this.L1);
    }

    public final void P0() {
        ArrayList<dsb> arrayList;
        boolean z;
        uzc uzcVar;
        String G;
        String G2;
        ArrayList<dsb> arrayList2;
        uzc uzcVar2;
        uzc uzcVar3;
        uzc uzcVar4;
        uzc uzcVar5;
        int i;
        int i2;
        uzc uzcVar6;
        boolean z2;
        uzc uzcVar7;
        if (this.p1 == null) {
            return;
        }
        jpd jpdVar = this.L1;
        int i3 = 1;
        byte b = 0;
        if (jpdVar == null || (arrayList = jpdVar.documents) == null || arrayList.isEmpty()) {
            ArrayList arrayList3 = this.Q1;
            if (arrayList3 == null) {
                K0(new w1b(this, b), md6.M0(2131751964, null), eve.h5);
                return;
            }
            x76 x76Var = this.p1;
            ArrayList arrayList4 = this.R1;
            x76Var.setText(md6.G(arrayList4 != null ? arrayList4.size() : arrayList3.size(), "Stickers", new Object[0]));
            HashMap hashMap = this.S1;
            if (hashMap != null && !hashMap.isEmpty()) {
                K0(null, md6.M0(2131748871, null), eve.k5);
                this.s1.setEnabled(false);
                return;
            } else {
                w1b w1bVar = new w1b(this, (byte) 14);
                ArrayList arrayList5 = this.R1;
                K0(w1bVar, md6.a0("ImportStickers", null, 2131748884, md6.G(arrayList5 != null ? arrayList5.size() : arrayList3.size(), "Stickers", new Object[0])), eve.h5);
                this.s1.setEnabled(true);
                return;
            }
        }
        CharSequence m = lw3.m(this.L1.set.title, this.p1.getPaint().getFontMetricsInt(), false, null, 0);
        try {
            Pattern pattern = this.k1;
            if (pattern == null) {
                pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                this.k1 = pattern;
            }
            Matcher matcher = pattern.matcher(m);
            SpannableStringBuilder spannableStringBuilder = null;
            while (matcher.find()) {
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder(m);
                }
                int start = matcher.start();
                int end = matcher.end();
                if (this.L1.set.title.charAt(start) != '@') {
                    start++;
                }
                spannableStringBuilder.setSpan(new lj((Object) this, m.subSequence(start + 1, end).toString(), (byte) 6), start, end, 0);
            }
            if (spannableStringBuilder != null) {
                m = spannableStringBuilder;
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        this.p1.setText(m);
        if (G0()) {
            int measuredWidth = this.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pm.q.x;
            }
            this.m1.d = Math.max(1, measuredWidth / pm.M(pm.S1() ? 60.0f : 45.0f));
        } else {
            this.m1.d = 5;
        }
        this.F1.x1(this.m1.d);
        jpd jpdVar2 = this.L1;
        int i4 = -1;
        if (jpdVar2 == null || (uzcVar7 = jpdVar2.set) == null || !uzcVar7.emojis || yhf.h(this.a).p() || this.W1 != null) {
            this.t1.setVisibility(4);
        } else if (this.L1.documents != null) {
            for (int i5 = 0; i5 < this.L1.documents.size(); i5++) {
                if (!n57.A3(this.L1.documents.get(i5))) {
                    this.t1.setVisibility(0);
                    this.s1.setBackground(null);
                    K0(null, null, -1);
                    this.t1.b(md6.M0(2131743216, null), new w1b(this, (byte) 8), false);
                    return;
                }
            }
        }
        ut6 e0 = ut6.e0(this.a);
        jpd jpdVar3 = this.L1;
        if (jpdVar3 == null || (uzcVar6 = jpdVar3.set) == null || !uzcVar6.emojis) {
            z = jpdVar3 == null || (uzcVar = jpdVar3.set) == null || !e0.E0(uzcVar.id, true);
        } else {
            ArrayList u0 = e0.u0(5);
            for (int i6 = 0; u0 != null && i6 < u0.size(); i6++) {
                if (u0.get(i6) != null && ((jpd) u0.get(i6)).set != null && ((jpd) u0.get(i6)).set.id == this.L1.set.id) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
            z = !z2;
        }
        xy xyVar = this.W1;
        if (xyVar != null) {
            w1b w1bVar2 = new w1b(this, (byte) 9);
            boolean z3 = ((gf5) xyVar.d).R;
            boolean z4 = xyVar.b;
            String M0 = z3 ? md6.M0(z4 ? 2131745841 : 2131745067, null) : md6.M0(z4 ? 2131745840 : 2131745066, null);
            if (this.W1.b) {
                i = eve.k7;
                i2 = -1;
            } else {
                i = eve.Bi;
                i2 = eve.xi;
                i4 = eve.zi;
            }
            L0(w1bVar2, M0, i, i2, i4);
            return;
        }
        if (z) {
            jpd jpdVar4 = this.L1;
            if (jpdVar4 != null && (uzcVar5 = jpdVar4.set) != null && uzcVar5.emojis) {
                i3 = 5;
            } else if (jpdVar4 == null || (uzcVar4 = jpdVar4.set) == null || !uzcVar4.masks) {
                i3 = 0;
            }
            if (!e0.a0[i3]) {
                e0.E(i3);
                L0(null, "", -1, -1, -1);
                return;
            }
        }
        jpd jpdVar5 = this.L1;
        if (z) {
            if (jpdVar5 != null && (uzcVar3 = jpdVar5.set) != null && uzcVar3.masks) {
                ArrayList<dsb> arrayList6 = jpdVar5.documents;
                G2 = md6.G(arrayList6 == null ? 0 : arrayList6.size(), "AddManyMasksCount", new Object[0]);
            } else if (jpdVar5 == null || (uzcVar2 = jpdVar5.set) == null || !uzcVar2.emojis) {
                G2 = md6.G((jpdVar5 == null || (arrayList2 = jpdVar5.documents) == null) ? 0 : arrayList2.size(), "AddManyStickersCount", new Object[0]);
            } else {
                ArrayList<dsb> arrayList7 = jpdVar5.documents;
                G2 = md6.G(arrayList7 == null ? 0 : arrayList7.size(), "AddManyEmojiCount", new Object[0]);
            }
            L0(new w1b(this, (byte) 10), G2, eve.Bi, eve.xi, eve.zi);
        } else {
            uzc uzcVar8 = jpdVar5.set;
            boolean z5 = uzcVar8.creator;
            if (z5) {
                G = md6.M0(this.K1 ? 2131751277 : 2131751144, null);
            } else if (uzcVar8.masks) {
                G = md6.G(jpdVar5.documents.size(), "RemoveManyMasksCount", new Object[0]);
            } else {
                boolean z6 = uzcVar8.emojis;
                ArrayList<dsb> arrayList8 = jpdVar5.documents;
                G = z6 ? md6.G(arrayList8.size(), "RemoveManyEmojiCount", new Object[0]) : md6.G(arrayList8.size(), "RemoveManyStickersCount", new Object[0]);
            }
            String str = G;
            if (z5) {
                L0(new w1b(this, (byte) 11), str, eve.Bi, eve.xi, eve.zi);
            } else if (this.L1.set.official) {
                K0(new w1b(this, (byte) 12), str, eve.k7);
            } else {
                K0(new w1b(this, (byte) 13), str, eve.k7);
            }
        }
        this.m1.f();
    }

    public final void Q0() {
        if (this.l1.getChildCount() <= 0) {
            M0(this.l1.getPaddingTop());
            return;
        }
        int i = 0;
        View view = null;
        int i2 = -1;
        for (int i3 = 0; i3 < this.l1.getChildCount(); i3++) {
            View childAt = this.l1.getChildAt(i3);
            this.l1.getClass();
            int U = RecyclerView.U(childAt);
            if (i2 == -1 || i2 > U) {
                view = childAt;
                i2 = U;
            }
        }
        if (view == null || view.getTop() < 0) {
            J0(0, true);
        } else {
            int top = view.getTop();
            J0(0, false);
            i = top;
        }
        J0(1, true);
        if (this.X1 != i) {
            M0(i);
        }
    }

    public final void R0() {
        jpd jpdVar;
        Point point = pm.q;
        int min = (int) ((Math.min(point.x, point.y) / 2) / pm.p);
        if (this.Q1 != null) {
            this.w1.setText(md6.M0(2131748870, null));
            fwe.X(this.w1, eve.k7, this.K0);
            float f = min;
            this.y1.setLayoutParams(f2i.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(f2i.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
            return;
        }
        if (this.U1 == null || ((jpdVar = this.L1) != null && jpdVar.set.masks)) {
            this.w1.setText(md6.M0(2131751964, null));
            this.y1.setLayoutParams(f2i.e(min, min, 17));
            this.z1.setLayoutParams(f2i.e(min, min, 17));
            this.w1.setVisibility(8);
            this.x1.setVisibility(8);
            return;
        }
        this.w1.setText(md6.M0(2131745112, null));
        float f2 = min;
        this.y1.setLayoutParams(f2i.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.z1.setLayoutParams(f2i.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.w1.setVisibility(0);
        this.x1.setVisibility(0);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            b78 b78Var = this.l1;
            if (b78Var != null) {
                int childCount = b78Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    this.l1.getChildAt(i3).invalidate();
                }
                return;
            }
            return;
        }
        if (i == jq7.W1) {
            HashMap hashMap = this.S1;
            if (hashMap != null) {
                String str = (String) objArr[0];
                o6a o6aVar = (o6a) hashMap.get(str);
                if (o6aVar != null) {
                    o6aVar.a(this.a, (qzb) objArr[1], new y9a((Object) this, (Object) str, (Object) o6aVar, (byte) 26));
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.X1) {
            HashMap hashMap2 = this.S1;
            if (hashMap2 != null) {
                o6a o6aVar2 = (o6a) hashMap2.remove((String) objArr[0]);
                if (o6aVar2 != null) {
                    I0(o6aVar2);
                }
                if (this.S1.isEmpty()) {
                    P0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.z0) {
            if (this.O1 != null) {
                ut6 e0 = ut6.e0(this.a);
                String str2 = this.O1.short_name;
                r5 = str2 != null ? e0.r0(str2) : null;
                if (r5 == null) {
                    r5 = e0.q0(this.O1.id);
                }
            }
            if (r5 != null && r5 != this.L1) {
                this.L1 = r5;
                H0();
            }
            P0();
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public void dismiss() {
        super.dismiss();
        this.e2.s(false);
        Runnable runnable = this.l2;
        if (runnable != null) {
            runnable.run();
        }
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        jq7.e().n(this, jq7.r4);
        if (this.Q1 != null) {
            ArrayList arrayList = this.R1;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    o6a o6aVar = (o6a) this.R1.get(i);
                    if (!o6aVar.c) {
                        sc4.I(this.a).b(o6aVar.a, false);
                    }
                    if (o6aVar.e) {
                        new File(o6aVar.a).delete();
                    }
                }
            }
            jq7.f(this.a).n(this, jq7.W1);
            jq7.f(this.a).n(this, jq7.X1);
        }
        jq7.f(this.a).n(this, jq7.z0);
        jq7.e().k(jq7.m1, 4);
    }

    @Override // ny0, sh0
    public final void m(Runnable runnable) {
        this.l2 = runnable;
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        N0(false);
        try {
            int u0 = eve.u0(eve.b5, this.K0);
            if (this.t0 != null && u0 != this.o2) {
                this.o2 = u0;
                p0(u0);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        if (aw2.e().E) {
            aw2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        w31.a((FrameLayout) this.b, new oz(this, (byte) 23));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        w31.h((FrameLayout) this.b);
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        jq7.e().k(jq7.l1, 4);
    }

    @Override // ny0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A8));
        hashSet.add(Integer.valueOf(eve.C5));
        hashSet.add(Integer.valueOf(eve.z8));
        hashSet.add(Integer.valueOf(eve.y8));
        hashSet.add(Integer.valueOf(eve.sj));
        hashSet.add(Integer.valueOf(eve.f5));
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        if (this.L1 != null) {
            jpd x0 = rd7.w1(this.a).x0(this.L1);
            this.L1 = x0;
            if (x0 == null) {
                dismiss();
            }
        }
    }

    public i2b(Context context, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(1, (ave) null, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new sq((byte) 10);
        this.f2 = new cla(this, (byte) 3);
        D();
        this.G1 = (Activity) context;
        this.Q1 = arrayList;
        this.T1 = str;
        Utilities.e.b(new y9a((Object) this, (Object) arrayList, (Object) arrayList2, (byte) 24));
        F0(context);
    }

    public i2b(Context context, e eVar, a5c a5cVar, jpd jpdVar, f2b f2bVar, ave aveVar) {
        super(1, aveVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new sq((byte) 10);
        this.f2 = new cla(this, (byte) 3);
        D();
        this.U1 = f2bVar;
        this.O1 = a5cVar;
        this.L1 = jpdVar;
        this.E1 = eVar;
        H0();
        F0(context);
    }
}

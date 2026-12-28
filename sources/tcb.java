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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class tcb extends dz0 implements uv7 {
    public i79 A1;
    public final AnimatorSet[] B1;
    public final View[] C1;
    public j1b D1;
    public final e E1;
    public r32 F1;
    public final Activity G1;
    public int H1;
    public int I1;
    public boolean J1;
    public boolean K1;
    public TLRPC.TL_messages_stickerSet L1;
    public TLRPC.Document M1;
    public ofa N1;
    public x7c O1;
    public ArrayList P1;
    public final ArrayList Q1;
    public ArrayList R1;
    public HashMap S1;
    public final String T1;
    public final qcb U1;
    public rcb V1;
    public xj5 W1;
    public int X1;
    public int Y1;
    public boolean Z1;
    public boolean a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public final qq e2;
    public final icb f2;
    public xna g2;
    public String h2;
    public int i2;
    public boolean j2;
    public Pattern k1;
    public String k2;
    public sc8 l1;
    public Runnable l2;
    public pcb m1;
    public ArrayList m2;
    public m16 n1;
    public int n2;
    public TLRPC.Document o1;
    public int o2;
    public kd6 p1;
    public r7 q1;
    public a8 r1;
    public vo s1;
    public ct8 t1;
    public FrameLayout u1;
    public FrameLayout v1;
    public TextView w1;
    public View x1;
    public cg0 y1;
    public TextView z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcb(Context context, Object obj, TLObject tLObject, wie wieVar) {
        super(1, wieVar, context, false);
        byte b = 0;
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new qq((byte) 9);
        this.f2 = new icb(this);
        this.K0 = wieVar;
        D();
        this.G1 = (Activity) context;
        mxd mxdVar = new mxd();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            l8c l8cVar = new l8c();
            f6c f6cVar = new f6c(b);
            l8cVar.id = f6cVar;
            f6cVar.id = photo.id;
            f6cVar.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            f6cVar.file_reference = bArr;
            if (bArr == null) {
                f6cVar.file_reference = new byte[0];
            }
            mxdVar.media = l8cVar;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            k8c k8cVar = new k8c();
            i3c i3cVar = new i3c(b);
            k8cVar.id = i3cVar;
            i3cVar.id = document.id;
            i3cVar.access_hash = document.access_hash;
            byte[] bArr2 = document.file_reference;
            i3cVar.file_reference = bArr2;
            if (bArr2 == null) {
                i3cVar.file_reference = new byte[0];
            }
            mxdVar.media = k8cVar;
        }
        oj8 oj8Var = (oj8) this;
        this.Y1 = ConnectionsManager.getInstance(this.a).sendRequest(mxdVar, new rv0((Object) oj8Var, obj, (Object) mxdVar, (Object) new ata(oj8Var, mxdVar, (byte) 10), (byte) 25));
        F0(context);
    }

    public static void C0(e eVar, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, TLRPC.Document document) {
        TLRPC.StickerSet stickerSet;
        if (eVar != null) {
            yv1 yv1Var = eVar instanceof yv1 ? (yv1) eVar : null;
            boolean z = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.creator) ? false : true;
            if (document == null || !document.mime_type.equals("image/webp")) {
                nm.i3(new gh7(eVar, (Object) tL_messages_stickerSet, (Object) document, (Object) yv1Var, z, (byte) 22), 300L);
                return;
            }
            ArrayList arrayList = new ArrayList();
            og4.I(b6f.w0);
            File M = og4.M(document, null, true, true);
            if (M == null || !M.exists()) {
                return;
            }
            nm.i3(new gea(M, arrayList, eVar, yv1Var, document, z, tL_messages_stickerSet), 300L);
        }
    }

    public final void A0(TextView textView, String str, boolean z) {
        if (z) {
            textView.setText(ki6.M0(2131748877, null));
            cke.X(textView, aje.q6, this.K0);
            this.j2 = true;
            this.h2 = str;
            return;
        }
        xna xnaVar = this.g2;
        if (xnaVar != null) {
            nm.r(xnaVar);
            this.g2 = null;
            this.h2 = null;
            if (this.i2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.i2, true);
            }
        }
        if (TextUtils.isEmpty(str)) {
            textView.setText(ki6.M0(2131748879, null));
            cke.X(textView, aje.k5, this.K0);
            return;
        }
        this.j2 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                textView.setText(ki6.M0(2131748875, null));
                cke.X(textView, aje.j7, this.K0);
                return;
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    textView.setText(ki6.M0(2131748879, null));
                    cke.X(textView, aje.j7, this.K0);
                    return;
                }
            }
        }
        if (str == null || str.length() < 5) {
            textView.setText(ki6.M0(2131748873, null));
            cke.X(textView, aje.j7, this.K0);
        } else {
            if (str.length() > 32) {
                textView.setText(ki6.M0(2131748874, null));
                cke.X(textView, aje.j7, this.K0);
                return;
            }
            textView.setText(ki6.M0(2131748876, null));
            cke.X(textView, aje.z6, this.K0);
            this.h2 = str;
            xna xnaVar2 = new xna((Object) this, (Object) str, (Object) textView, (byte) 26);
            this.g2 = xnaVar2;
            nm.i3(xnaVar2, 300L);
        }
    }

    public final void B0() {
        if (this.K1) {
            this.n1.h(null);
            this.K1 = false;
            this.e2.r(true);
            nm.e0(this.l1, new ao0((byte) 27));
            this.q1.postDelayed(new gcb(this, (byte) 0), 200L);
            this.s1.c(ki6.M0(2131751144, null), true, true);
        }
    }

    public final void D0() {
        if (this.K1) {
            return;
        }
        this.n1.h(this.l1);
        byte b = 1;
        this.K1 = true;
        qq qqVar = this.e2;
        boolean z = false;
        qqVar.r(false);
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        ArrayList arrayList = (ArrayList) qqVar.d;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 6; i++) {
                arrayList.add(valueOf);
                ((ArrayList) qqVar.e).add(valueOf);
                ((ArrayList) qqVar.f).add(valueOf);
            }
        }
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            long nextFloat = (long) (Utilities.b.nextFloat() * 300.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, -2.0f, 0.0f, 2.0f, 0.0f);
            ofFloat.addUpdateListener(new scb(qqVar, i2, (byte) 3));
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setCurrentPlayTime(nextFloat);
            ofFloat.setDuration(300L);
            ofFloat.start();
            float M = nm.M(0.5f);
            boolean z2 = z;
            float f2 = f;
            float[] fArr = new float[5];
            fArr[z2 ? 1 : 0] = f2;
            fArr[1] = M;
            fArr[2] = f2;
            fArr[3] = -M;
            fArr[4] = f2;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr);
            ofFloat2.addUpdateListener(new scb(qqVar, i2, (byte) 4));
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
            ofFloat3.addUpdateListener(new scb(qqVar, i2, (byte) 5));
            ofFloat3.setRepeatCount(-1);
            ofFloat3.setRepeatMode(1);
            ofFloat3.setInterpolator(new LinearInterpolator());
            ofFloat3.setCurrentPlayTime(nextFloat);
            ofFloat3.setDuration(300L);
            ofFloat3.start();
            ((ArrayList) qqVar.a).add(ofFloat);
            ((ArrayList) qqVar.b).add(ofFloat2);
            ((ArrayList) qqVar.c).add(ofFloat3);
            i2++;
            z = z2 ? 1 : 0;
            f = f2;
        }
        nm.e0(this.l1, new ao0((byte) 28));
        this.q1.postDelayed(new gcb(this, b), 200L);
        this.s1.c(ki6.M0(2131751277, null), true, true);
    }

    public final void E0() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new jxa(this, (byte) 5));
        animatorSet.start();
    }

    public final void F0(Context context) {
        lcb lcbVar = new lcb(this, context);
        this.b = lcbVar;
        lcbVar.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i = this.v0;
        viewGroup.setPadding(i, 0, i, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 51);
        layoutParams.topMargin = nm.M(48.0f);
        View view = new View(context);
        View[] viewArr = this.C1;
        viewArr[0] = view;
        int i2 = aje.P5;
        cke.h(i2, this.K0, view);
        viewArr[0].setAlpha(0.0f);
        viewArr[0].setVisibility(4);
        viewArr[0].setTag(1);
        this.b.addView(viewArr[0], layoutParams);
        sc8 sc8Var = new sc8((byte) 8, context, this);
        this.l1 = sc8Var;
        sc8Var.setTag(14);
        sc8 sc8Var2 = this.l1;
        getContext();
        r32 r32Var = new r32(this);
        this.F1 = r32Var;
        sc8Var2.setLayoutManager(r32Var);
        this.F1.O = new ts0(this, (byte) 20);
        this.n1 = new m16(new mcb(this));
        sc8 sc8Var3 = this.l1;
        pcb pcbVar = new pcb(this, context);
        this.m1 = pcbVar;
        sc8Var3.setAdapter(pcbVar);
        this.l1.setVerticalScrollBarEnabled(false);
        byte b = 15;
        this.l1.i(new tj3(b));
        this.l1.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        this.l1.setClipToPadding(false);
        this.l1.setEnabled(true);
        cke.H(this.l1, aje.u5, this.K0);
        this.l1.setOnTouchListener(new b7(this, b));
        this.l1.setOnScrollListener(new hsa(this, (byte) 7));
        i79 i79Var = new i79(this, (byte) 19);
        this.A1 = i79Var;
        this.l1.setOnItemClickListener(i79Var);
        this.b.addView(this.l1, nqh.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 48.0f));
        j1b j1bVar = new j1b((byte) 3, context, this);
        this.D1 = j1bVar;
        this.b.addView(j1bVar, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.l1.setEmptyView(this.D1);
        this.D1.setOnTouchListener(new q52((byte) 22));
        kd6 kd6Var = new kd6(context, null);
        this.p1 = kd6Var;
        kd6Var.setLines(1);
        this.p1.setSingleLine(true);
        cke.X(this.p1, aje.d5, this.K0);
        this.p1.setTextSize(1, 20.0f);
        cke.G(this.p1, aje.e5, this.K0);
        this.p1.setEllipsize(TextUtils.TruncateAt.END);
        this.p1.setPadding(nm.M(18.0f), nm.M(6.0f), nm.M(18.0f), nm.M(6.0f));
        this.p1.setGravity(16);
        this.p1.setTypeface(nm.o());
        this.b.addView(this.p1, nqh.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        r7 r7Var = new r7(context, null, 0, aje.u0(aje.sj, this.K0), false, this.K0);
        this.q1 = r7Var;
        r7Var.setLongClickEnabled(false);
        this.q1.setSubMenuOpenSide(2);
        this.q1.setIcon(R.drawable.ic_ab_other);
        r7 r7Var2 = this.q1;
        int i3 = aje.wj;
        cke.R(r7Var2, aje.d0(aje.u0(i3, this.K0), 1, -1), null, cke.M(i3), this.K0);
        this.b.addView(this.q1, nqh.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        this.q1.e(1, R.drawable.msg_share, ki6.M0(2131744299, null));
        this.q1.e(2, R.drawable.msg_link, ki6.M0(2131751685, null));
        this.q1.setOnClickListener(new ecb(this, (byte) 1));
        this.q1.setDelegate(new fcb(this));
        this.q1.setContentDescription(ki6.M0(2131754834, null));
        this.q1.setVisibility(this.O1 != null ? 0 : 8);
        this.D1.addView(new RadialProgressView(context, null), nqh.e(-2, -2, 17));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, nm.i1(), 83);
        layoutParams2.bottomMargin = nm.M(48.0f);
        View view2 = new View(context);
        viewArr[1] = view2;
        cke.h(i2, this.K0, view2);
        this.b.addView(viewArr[1], layoutParams2);
        vo voVar = new vo(context, false, false, false);
        this.s1 = voVar;
        int i4 = aje.b5;
        int u0 = aje.u0(i4, this.K0);
        int i5 = aje.c6;
        wu9 e0 = aje.e0(u0, aje.u0(i5, this.K0));
        yje M = cke.M(i4);
        yje M2 = cke.M(i5);
        wie wieVar = this.K0;
        voVar.setBackground(e0);
        cke.j(voVar, e0, M, M2, wieVar);
        vo voVar2 = this.s1;
        int i6 = aje.h5;
        this.d2 = i6;
        cke.U(voVar2, i6, this.K0);
        this.s1.setTextSize(nm.M(14.0f));
        this.s1.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        this.s1.setTypeface(nm.o());
        this.s1.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        this.u1 = frameLayout;
        frameLayout.addView(this.s1, nqh.c(48.0f, -1));
        this.b.addView(this.u1, nqh.e(-1, -2, 83));
        ct8 ct8Var = new ct8(nm.M(24.0f), this.K0, context, false);
        this.t1 = ct8Var;
        ct8Var.setIcon(R.raw.unlock_icon);
        this.t1.setVisibility(4);
        this.b.addView(this.t1, nqh.d(-1, 48.0f, 87, 8.0f, 0.0f, 8.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v1 = frameLayout2;
        frameLayout2.setVisibility(8);
        this.v1.setSoundEffectsEnabled(false);
        this.b.addView(this.v1, nqh.c(-1.0f, -1));
        this.v1.setOnClickListener(new ecb(this, (byte) 2));
        cg0 cg0Var = new cg0(context);
        this.y1 = cg0Var;
        cg0Var.setAspectFit(true);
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
        cke.X(this.w1, i6, this.K0);
        cke.R(this.w1, aje.e0(aje.u0(i4, this.K0), aje.u0(i5, this.K0)), cke.M(i4), cke.M(i5), this.K0);
        this.w1.setGravity(17);
        this.w1.setPadding(nm.M(29.0f), 0, nm.M(29.0f), 0);
        this.w1.setTypeface(nm.o());
        this.v1.addView(this.w1, nqh.e(-1, 48, 83));
        this.w1.setOnClickListener(new ecb(this, (byte) 3));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, nm.i1(), 83);
        layoutParams3.bottomMargin = nm.M(48.0f);
        View view3 = new View(context);
        this.x1 = view3;
        cke.h(i2, this.K0, view3);
        this.v1.addView(this.x1, layoutParams3);
        yv7.e().b(this, yv7.r4);
        if (this.Q1 != null) {
            yv7.f(this.a).b(this, yv7.W1);
            yv7.f(this.a).b(this, yv7.X1);
        }
        yv7.f(this.a).b(this, yv7.z0);
        P0();
        R0();
        O0();
        N0(false);
        this.m1.f();
    }

    public final boolean G0() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.L1;
        if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis) {
            return tL_messages_stickerSet == null && this.J1;
        }
        return true;
    }

    public final void H0() {
        String str;
        if (this.O1 != null) {
            sy6 e0 = sy6.e0(this.a);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.L1;
            if (tL_messages_stickerSet == null && (str = this.O1.short_name) != null) {
                tL_messages_stickerSet = e0.r0(str);
                this.L1 = tL_messages_stickerSet;
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
            if (tL_messages_stickerSet == null) {
                tL_messages_stickerSet2 = e0.q0(this.O1.id);
                this.L1 = tL_messages_stickerSet2;
            }
            if (tL_messages_stickerSet2 == null) {
                h0e h0eVar = new h0e();
                h0eVar.stickerset = this.O1;
                ConnectionsManager.getInstance(this.a).sendRequest(h0eVar, new ata(this, e0, (byte) 9));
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

    public final void I0(ofa ofaVar) {
        int indexOf = this.R1.indexOf(ofaVar);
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
            animatorSetArr[i].addListener(new x5(this, i, z));
            animatorSetArr[i].start();
        }
    }

    public final void K0(View.OnClickListener onClickListener, String str, int i) {
        L0(onClickListener, str, i, -1, -1);
    }

    public final void L0(View.OnClickListener onClickListener, String str, int i, int i2, int i3) {
        if (i >= 0) {
            vo voVar = this.s1;
            this.d2 = i;
            cke.U(voVar, i, this.K0);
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
            vo voVar2 = this.s1;
            int i4 = aje.b5;
            int u0 = aje.u0(i4, this.K0);
            int i5 = aje.k7;
            cke.R(voVar2, aje.e0(u0, aje.q1(0.1f, aje.u0(i5, this.K0))), cke.M(i4), cke.K(0.1f, i5), this.K0);
            this.u1.setBackgroundColor(0);
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            int M = nm.M(48.0f);
            marginLayoutParams2.bottomMargin = M;
            marginLayoutParams3.bottomMargin = M;
            marginLayoutParams4.bottomMargin = M;
            if (this.s1.getAlpha() < 1.0f) {
                vs8.u(this.s1.animate().alpha(1.0f), h63.h, 240L);
            }
        } else {
            vo voVar3 = this.s1;
            int M2 = nm.M(24.0f);
            int u02 = aje.u0(i2, this.K0);
            int u03 = aje.u0(i3, this.K0);
            cke.R(voVar3, aje.h0(M2, M2, M2, M2, u02, u03, u03), cke.M(i2), cke.M(i3), this.K0);
            cke.h(aje.b5, this.K0, this.u1);
            int M3 = nm.M(8.0f);
            marginLayoutParams.bottomMargin = M3;
            marginLayoutParams.rightMargin = M3;
            marginLayoutParams.topMargin = M3;
            marginLayoutParams.leftMargin = M3;
            int M4 = nm.M(64.0f);
            marginLayoutParams2.bottomMargin = M4;
            marginLayoutParams3.bottomMargin = M4;
            marginLayoutParams4.bottomMargin = M4;
            if (this.s1.getAlpha() < 1.0f) {
                vs8.u(this.s1.animate().alpha(1.0f), h63.h, 240L);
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
        this.p1.setHighlightColor(aje.u0(aje.f5, this.K0));
        this.v1.setBackgroundColor(aje.u0(aje.b5, this.K0) & (-536870913));
        this.q1.setIconColor(aje.u0(aje.sj, this.K0));
        this.q1.O(aje.u0(aje.y8, this.K0), false);
        this.q1.O(aje.u0(aje.z8, this.K0), true);
        this.q1.setPopupItemsSelectorColor(aje.u0(aje.C5, this.K0));
        this.q1.I(aje.u0(aje.A8, this.K0));
        if (this.r1 != null) {
            int u0 = aje.u0(aje.k7, this.K0);
            this.r1.d(u0, u0);
            this.r1.setSelectorColor(aje.q1(0.1f, u0));
            if (this.r1.getRightIcon() != null && u0 != this.n2) {
                this.n2 = u0;
                this.r1.getRightIcon().setColorFilter(u0);
            }
        }
        if (z) {
            if (aje.g1() && this.m2 == null) {
                ArrayList O = O();
                this.m2 = O;
                int size = O.size();
                for (int i = 0; i < size; i++) {
                    ((eke) this.m2.get(i)).g = null;
                }
            }
            int size2 = this.m2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                eke ekeVar = (eke) this.m2.get(i2);
                ekeVar.e(aje.u0(ekeVar.e, this.K0), false, false);
            }
        }
        if (aje.g1() || this.m2 == null) {
            return;
        }
        this.m2 = null;
    }

    @Override // dz0
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 20);
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.t0};
        int i = aje.b5;
        arrayList.add(new eke(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (dke) null, i));
        arrayList.add(new eke(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.rj));
        if (this.m1.r.P1 != null) {
            xc4.a(arrayList, v20Var);
        }
        arrayList.add(new eke(this.q1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.wj));
        arrayList.add(new eke(this.s1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        vo voVar = this.s1;
        int i2 = aje.c6;
        arrayList.add(new eke(voVar, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.s1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, this.d2));
        arrayList.add(new eke(this.w1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.w1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        return arrayList;
    }

    public final void O0() {
        if (this.b == null || b6f.h(this.a).p()) {
            return;
        }
        xa7.h4(this.L1);
    }

    public final void P0() {
        ArrayList<TLRPC.Document> arrayList;
        boolean z;
        TLRPC.StickerSet stickerSet;
        String G;
        String G2;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet2;
        TLRPC.StickerSet stickerSet3;
        TLRPC.StickerSet stickerSet4;
        TLRPC.StickerSet stickerSet5;
        TLRPC.StickerSet stickerSet6;
        boolean z2;
        TLRPC.StickerSet stickerSet7;
        if (this.p1 == null) {
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.L1;
        int i = 1;
        byte b = 0;
        if (tL_messages_stickerSet == null || (arrayList = tL_messages_stickerSet.documents) == null || arrayList.isEmpty()) {
            ArrayList arrayList3 = this.Q1;
            if (arrayList3 == null) {
                K0(new ecb(this, b), ki6.M0(2131751964, null), aje.h5);
                return;
            }
            kd6 kd6Var = this.p1;
            ArrayList arrayList4 = this.R1;
            kd6Var.setText(ki6.G(arrayList4 != null ? arrayList4.size() : arrayList3.size(), "Stickers", new Object[0]));
            HashMap hashMap = this.S1;
            if (hashMap != null && !hashMap.isEmpty()) {
                K0(null, ki6.M0(2131748871, null), aje.k5);
                this.s1.setEnabled(false);
                return;
            } else {
                ecb ecbVar = new ecb(this, (byte) 14);
                ArrayList arrayList5 = this.R1;
                K0(ecbVar, ki6.a0("ImportStickers", null, 2131748884, ki6.G(arrayList5 != null ? arrayList5.size() : arrayList3.size(), "Stickers", new Object[0])), aje.h5);
                this.s1.setEnabled(true);
                return;
            }
        }
        CharSequence m = nz3.m(this.L1.set.title, this.p1.getPaint().getFontMetricsInt(), false, null, 0);
        byte b2 = 5;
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
                spannableStringBuilder.setSpan(new jj(this, m.subSequence(start + 1, end).toString(), b2), start, end, 0);
            }
            if (spannableStringBuilder != null) {
                m = spannableStringBuilder;
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        this.p1.setText(m);
        if (G0()) {
            int measuredWidth = this.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = nm.q.x;
            }
            this.m1.d = Math.max(1, measuredWidth / nm.M(nm.S1() ? 60.0f : 45.0f));
        } else {
            this.m1.d = 5;
        }
        this.F1.x1(this.m1.d);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.L1;
        if (tL_messages_stickerSet2 == null || (stickerSet7 = tL_messages_stickerSet2.set) == null || !stickerSet7.emojis || b6f.h(this.a).p() || this.W1 != null) {
            this.t1.setVisibility(4);
        } else if (this.L1.documents != null) {
            for (int i2 = 0; i2 < this.L1.documents.size(); i2++) {
                if (!xa7.z3(this.L1.documents.get(i2))) {
                    this.t1.setVisibility(0);
                    this.s1.setBackground(null);
                    K0(null, null, -1);
                    this.t1.b(ki6.M0(2131743314, null), new ecb(this, (byte) 8), false);
                    return;
                }
            }
        }
        sy6 e0 = sy6.e0(this.a);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.L1;
        if (tL_messages_stickerSet3 == null || (stickerSet6 = tL_messages_stickerSet3.set) == null || !stickerSet6.emojis) {
            z = tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !e0.E0(stickerSet.id, true);
        } else {
            ArrayList u0 = e0.u0(5);
            for (int i3 = 0; u0 != null && i3 < u0.size(); i3++) {
                if (u0.get(i3) != null && ((TLRPC.TL_messages_stickerSet) u0.get(i3)).set != null && ((TLRPC.TL_messages_stickerSet) u0.get(i3)).set.id == this.L1.set.id) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
            z = !z2;
        }
        xj5 xj5Var = this.W1;
        if (xj5Var != null) {
            ecb ecbVar2 = new ecb(this, (byte) 9);
            boolean z3 = xj5Var.c.R;
            boolean z4 = xj5Var.a;
            String M0 = z3 ? ki6.M0(z4 ? 2131745874 : 2131745100, null) : ki6.M0(z4 ? 2131745873 : 2131745099, null);
            boolean z5 = this.W1.a;
            L0(ecbVar2, M0, z5 ? aje.k7 : aje.Bi, !z5 ? aje.xi : -1, z5 ? -1 : aje.zi);
            return;
        }
        if (z) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = this.L1;
            if (tL_messages_stickerSet4 != null && (stickerSet5 = tL_messages_stickerSet4.set) != null && stickerSet5.emojis) {
                i = 5;
            } else if (tL_messages_stickerSet4 == null || (stickerSet4 = tL_messages_stickerSet4.set) == null || !stickerSet4.masks) {
                i = 0;
            }
            if (!e0.a0[i]) {
                e0.E(i);
                L0(null, "", -1, -1, -1);
                return;
            }
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = this.L1;
        if (z) {
            if (tL_messages_stickerSet5 != null && (stickerSet3 = tL_messages_stickerSet5.set) != null && stickerSet3.masks) {
                ArrayList<TLRPC.Document> arrayList6 = tL_messages_stickerSet5.documents;
                G2 = ki6.G(arrayList6 == null ? 0 : arrayList6.size(), "AddManyMasksCount", new Object[0]);
            } else if (tL_messages_stickerSet5 == null || (stickerSet2 = tL_messages_stickerSet5.set) == null || !stickerSet2.emojis) {
                G2 = ki6.G((tL_messages_stickerSet5 == null || (arrayList2 = tL_messages_stickerSet5.documents) == null) ? 0 : arrayList2.size(), "AddManyStickersCount", new Object[0]);
            } else {
                ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet5.documents;
                G2 = ki6.G(arrayList7 == null ? 0 : arrayList7.size(), "AddManyEmojiCount", new Object[0]);
            }
            L0(new ecb(this, (byte) 10), G2, aje.Bi, aje.xi, aje.zi);
        } else {
            TLRPC.StickerSet stickerSet8 = tL_messages_stickerSet5.set;
            boolean z6 = stickerSet8.creator;
            if (z6) {
                G = ki6.M0(this.K1 ? 2131751277 : 2131751144, null);
            } else if (stickerSet8.masks) {
                G = ki6.G(tL_messages_stickerSet5.documents.size(), "RemoveManyMasksCount", new Object[0]);
            } else {
                boolean z7 = stickerSet8.emojis;
                ArrayList<TLRPC.Document> arrayList8 = tL_messages_stickerSet5.documents;
                G = z7 ? ki6.G(arrayList8.size(), "RemoveManyEmojiCount", new Object[0]) : ki6.G(arrayList8.size(), "RemoveManyStickersCount", new Object[0]);
            }
            String str = G;
            if (z6) {
                L0(new ecb(this, (byte) 11), str, aje.Bi, aje.xi, aje.zi);
            } else if (this.L1.set.official) {
                K0(new ecb(this, (byte) 12), str, aje.k7);
            } else {
                K0(new ecb(this, (byte) 13), str, aje.k7);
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
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        Point point = nm.q;
        int min = (int) ((Math.min(point.x, point.y) / 2) / nm.p);
        if (this.Q1 != null) {
            this.w1.setText(ki6.M0(2131748870, null));
            cke.X(this.w1, aje.k7, this.K0);
            float f = min;
            this.y1.setLayoutParams(nqh.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(nqh.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
            return;
        }
        if (this.U1 == null || ((tL_messages_stickerSet = this.L1) != null && tL_messages_stickerSet.set.masks)) {
            this.w1.setText(ki6.M0(2131751964, null));
            this.y1.setLayoutParams(nqh.e(min, min, 17));
            this.z1.setLayoutParams(nqh.e(min, min, 17));
            this.w1.setVisibility(8);
            this.x1.setVisibility(8);
            return;
        }
        this.w1.setText(ki6.M0(2131745145, null));
        float f2 = min;
        this.y1.setLayoutParams(nqh.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.z1.setLayoutParams(nqh.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.w1.setVisibility(0);
        this.x1.setVisibility(0);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            sc8 sc8Var = this.l1;
            if (sc8Var != null) {
                int childCount = sc8Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    this.l1.getChildAt(i3).invalidate();
                }
                return;
            }
            return;
        }
        if (i == yv7.W1) {
            HashMap hashMap = this.S1;
            if (hashMap != null) {
                String str = (String) objArr[0];
                ofa ofaVar = (ofa) hashMap.get(str);
                if (ofaVar != null) {
                    ofaVar.a(this.a, (p3c) objArr[1], new xna((Object) this, (Object) str, (Object) ofaVar, (byte) 24));
                    return;
                }
                return;
            }
            return;
        }
        if (i == yv7.X1) {
            HashMap hashMap2 = this.S1;
            if (hashMap2 != null) {
                ofa ofaVar2 = (ofa) hashMap2.remove((String) objArr[0]);
                if (ofaVar2 != null) {
                    I0(ofaVar2);
                }
                if (this.S1.isEmpty()) {
                    P0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == yv7.z0) {
            if (this.O1 != null) {
                sy6 e0 = sy6.e0(this.a);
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

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public void dismiss() {
        super.dismiss();
        this.e2.r(false);
        Runnable runnable = this.l2;
        if (runnable != null) {
            runnable.run();
        }
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        yv7.e().n(this, yv7.r4);
        if (this.Q1 != null) {
            ArrayList arrayList = this.R1;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ofa ofaVar = (ofa) this.R1.get(i);
                    if (!ofaVar.c) {
                        og4.I(this.a).b(ofaVar.a, false);
                    }
                    if (ofaVar.e) {
                        new File(ofaVar.a).delete();
                    }
                }
            }
            yv7.f(this.a).n(this, yv7.W1);
            yv7.f(this.a).n(this, yv7.X1);
        }
        yv7.f(this.a).n(this, yv7.z0);
        yv7.e().k(yv7.m1, 4);
    }

    @Override // dz0, zh0
    public final void m(Runnable runnable) {
        this.l2 = runnable;
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        N0(false);
        try {
            int u0 = aje.u0(aje.b5, this.K0);
            if (this.t0 != null && u0 != this.o2) {
                this.o2 = u0;
                p0(u0);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        if (my2.e().E) {
            my2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        n41.a((FrameLayout) this.b, new tz(this, (byte) 23));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        n41.h((FrameLayout) this.b);
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        yv7.e().k(yv7.l1, 4);
    }

    @Override // dz0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A8));
        hashSet.add(Integer.valueOf(aje.C5));
        hashSet.add(Integer.valueOf(aje.z8));
        hashSet.add(Integer.valueOf(aje.y8));
        hashSet.add(Integer.valueOf(aje.sj));
        hashSet.add(Integer.valueOf(aje.f5));
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        if (this.L1 != null) {
            TLRPC.TL_messages_stickerSet y0 = gj7.w1(this.a).y0(this.L1);
            this.L1 = y0;
            if (y0 == null) {
                dismiss();
            }
        }
    }

    public tcb(Context context, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(1, (wie) null, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new qq((byte) 9);
        this.f2 = new icb(this);
        D();
        this.G1 = (Activity) context;
        this.Q1 = arrayList;
        this.T1 = str;
        Utilities.e.b(new xna((Object) this, (Object) arrayList, (Object) arrayList2, (byte) 22));
        F0(context);
    }

    public tcb(Context context, e eVar, x7c x7cVar, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, qcb qcbVar, wie wieVar) {
        super(1, wieVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new qq((byte) 9);
        this.f2 = new icb(this);
        D();
        this.U1 = qcbVar;
        this.O1 = x7cVar;
        this.L1 = tL_messages_stickerSet;
        this.E1 = eVar;
        H0();
        F0(context);
    }
}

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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class cnb extends d01 implements m28 {
    public if9 A1;
    public final AnimatorSet[] B1;
    public final View[] C1;
    public ye6 D1;
    public final e E1;
    public o52 F1;
    public final Activity G1;
    public int H1;
    public int I1;
    public boolean J1;
    public boolean K1;
    public TLRPC.TL_messages_stickerSet L1;
    public TLRPC.Document M1;
    public qoa N1;
    public TLRPC.InputStickerSet O1;
    public ArrayList P1;
    public final ArrayList Q1;
    public ArrayList R1;
    public HashMap S1;
    public final String T1;
    public final zmb U1;
    public anb V1;
    public ip5 W1;
    public int X1;
    public int Y1;
    public boolean Z1;
    public boolean a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public final dr e2;
    public final rmb f2;
    public hxa g2;
    public String h2;
    public int i2;
    public boolean j2;
    public Pattern k1;
    public String k2;
    public uca l1;
    public Runnable l2;
    public ymb m1;
    public ArrayList m2;
    public c76 n1;
    public int n2;
    public TLRPC.Document o1;
    public int o2;
    public nj6 p1;
    public t7 q1;
    public c8 r1;
    public ip s1;
    public n09 t1;
    public FrameLayout u1;
    public FrameLayout v1;
    public TextView w1;
    public View x1;
    public vg0 y1;
    public TextView z1;

    public cnb(Context context, Object obj, TLObject tLObject, bqd bqdVar) {
        super(1, bqdVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new dr((byte) 9);
        this.f2 = new rmb(this);
        this.K0 = bqdVar;
        D();
        this.G1 = (Activity) context;
        d4d d4dVar = new d4d();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            z3c z3cVar = new z3c();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            z3cVar.id = tL_inputPhoto;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            tL_inputPhoto.file_reference = bArr;
            if (bArr == null) {
                tL_inputPhoto.file_reference = new byte[0];
            }
            d4dVar.media = z3cVar;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            y3c y3cVar = new y3c();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            y3cVar.id = tL_inputDocument;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            byte[] bArr2 = document.file_reference;
            tL_inputDocument.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument.file_reference = new byte[0];
            }
            d4dVar.media = y3cVar;
        }
        xq8 xq8Var = (xq8) this;
        this.Y1 = ConnectionsManager.getInstance(this.a).sendRequest(d4dVar, new rw0((Object) xq8Var, obj, (Object) d4dVar, (Object) new z2b(xq8Var, d4dVar, (byte) 10), (byte) 25));
        F0(context);
    }

    public static void C0(e eVar, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, TLRPC.Document document) {
        TLRPC.StickerSet stickerSet;
        if (eVar != null) {
            qx1 qx1Var = eVar instanceof qx1 ? (qx1) eVar : null;
            boolean z = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.creator) ? false : true;
            if (document == null || !document.mime_type.equals("image/webp")) {
                an.i3(new un7(eVar, (Object) tL_messages_stickerSet, (Object) document, (Object) qx1Var, z, (byte) 22), 300L);
                return;
            }
            ArrayList arrayList = new ArrayList();
            gk4.I(aee.w0);
            File M = gk4.M(document, null, true, true);
            if (M == null || !M.exists()) {
                return;
            }
            an.i3(new ina(M, arrayList, eVar, qx1Var, document, z, tL_messages_stickerSet), 300L);
        }
    }

    public final void A0(TextView textView, String str, boolean z) {
        if (z) {
            textView.setText(oo6.M0(2131748877, null));
            hrd.X(textView, fqd.q6, this.K0);
            this.j2 = true;
            this.h2 = str;
            return;
        }
        hxa hxaVar = this.g2;
        if (hxaVar != null) {
            an.r(hxaVar);
            this.g2 = null;
            this.h2 = null;
            if (this.i2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.i2, true);
            }
        }
        if (TextUtils.isEmpty(str)) {
            textView.setText(oo6.M0(2131748879, null));
            hrd.X(textView, fqd.k5, this.K0);
            return;
        }
        this.j2 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                textView.setText(oo6.M0(2131748875, null));
                hrd.X(textView, fqd.j7, this.K0);
                return;
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    textView.setText(oo6.M0(2131748879, null));
                    hrd.X(textView, fqd.j7, this.K0);
                    return;
                }
            }
        }
        if (str == null || str.length() < 5) {
            textView.setText(oo6.M0(2131748873, null));
            hrd.X(textView, fqd.j7, this.K0);
        } else {
            if (str.length() > 32) {
                textView.setText(oo6.M0(2131748874, null));
                hrd.X(textView, fqd.j7, this.K0);
                return;
            }
            textView.setText(oo6.M0(2131748876, null));
            hrd.X(textView, fqd.z6, this.K0);
            this.h2 = str;
            hxa hxaVar2 = new hxa((Object) this, (Object) str, (Object) textView, (byte) 26);
            this.g2 = hxaVar2;
            an.i3(hxaVar2, 300L);
        }
    }

    public final void B0() {
        if (this.K1) {
            this.n1.h(null);
            this.K1 = false;
            this.e2.p(true);
            an.e0(this.l1, new wo0((byte) 27));
            this.q1.postDelayed(new pmb(this, (byte) 0), 200L);
            this.s1.c(oo6.M0(2131751144, null), true, true);
        }
    }

    public final void D0() {
        if (this.K1) {
            return;
        }
        this.n1.h(this.l1);
        byte b = 1;
        this.K1 = true;
        dr drVar = this.e2;
        boolean z = false;
        drVar.p(false);
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        ArrayList arrayList = (ArrayList) drVar.d;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 6; i++) {
                arrayList.add(valueOf);
                ((ArrayList) drVar.e).add(valueOf);
                ((ArrayList) drVar.f).add(valueOf);
            }
        }
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            long nextFloat = (long) (Utilities.b.nextFloat() * 300.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, -2.0f, 0.0f, 2.0f, 0.0f);
            ofFloat.addUpdateListener(new bnb(drVar, i2, (byte) 3));
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setCurrentPlayTime(nextFloat);
            ofFloat.setDuration(300L);
            ofFloat.start();
            float M = an.M(0.5f);
            boolean z2 = z;
            float f2 = f;
            float[] fArr = new float[5];
            fArr[z2 ? 1 : 0] = f2;
            fArr[1] = M;
            fArr[2] = f2;
            fArr[3] = -M;
            fArr[4] = f2;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr);
            ofFloat2.addUpdateListener(new bnb(drVar, i2, (byte) 4));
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
            ofFloat3.addUpdateListener(new bnb(drVar, i2, (byte) 5));
            ofFloat3.setRepeatCount(-1);
            ofFloat3.setRepeatMode(1);
            ofFloat3.setInterpolator(new LinearInterpolator());
            ofFloat3.setCurrentPlayTime(nextFloat);
            ofFloat3.setDuration(300L);
            ofFloat3.start();
            ((ArrayList) drVar.a).add(ofFloat);
            ((ArrayList) drVar.b).add(ofFloat2);
            ((ArrayList) drVar.c).add(ofFloat3);
            i2++;
            z = z2 ? 1 : 0;
            f = f2;
        }
        an.e0(this.l1, new wo0((byte) 28));
        this.q1.postDelayed(new pmb(this, b), 200L);
        this.s1.c(oo6.M0(2131751277, null), true, true);
    }

    public final void E0() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new xbb(this, (byte) 4));
        animatorSet.start();
    }

    public final void F0(Context context) {
        umb umbVar = new umb(this, context);
        this.b = umbVar;
        umbVar.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i = this.v0;
        viewGroup.setPadding(i, 0, i, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 51);
        layoutParams.topMargin = an.M(48.0f);
        View view = new View(context);
        View[] viewArr = this.C1;
        viewArr[0] = view;
        int i2 = fqd.P5;
        hrd.h(i2, this.K0, view);
        viewArr[0].setAlpha(0.0f);
        viewArr[0].setVisibility(4);
        viewArr[0].setTag(1);
        this.b.addView(viewArr[0], layoutParams);
        uca ucaVar = new uca((byte) 6, context, this);
        this.l1 = ucaVar;
        ucaVar.setTag(14);
        uca ucaVar2 = this.l1;
        getContext();
        o52 o52Var = new o52(this);
        this.F1 = o52Var;
        ucaVar2.setLayoutManager(o52Var);
        byte b = 19;
        this.F1.O = new rt0(this, b);
        this.n1 = new c76(new vmb(this));
        uca ucaVar3 = this.l1;
        ymb ymbVar = new ymb(this, context);
        this.m1 = ymbVar;
        ucaVar3.setAdapter(ymbVar);
        this.l1.setVerticalScrollBarEnabled(false);
        this.l1.i(new qm3((byte) 14));
        this.l1.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        this.l1.setClipToPadding(false);
        this.l1.setEnabled(true);
        hrd.H(this.l1, fqd.u5, this.K0);
        this.l1.setOnTouchListener(new c7(this, (byte) 15));
        this.l1.setOnScrollListener(new obb(this, (byte) 4));
        if9 if9Var = new if9(this, b);
        this.A1 = if9Var;
        this.l1.setOnItemClickListener(if9Var);
        this.b.addView(this.l1, hyg.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 48.0f));
        ye6 ye6Var = new ye6((byte) 29, context, this);
        this.D1 = ye6Var;
        this.b.addView(ye6Var, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.l1.setEmptyView(this.D1);
        this.D1.setOnTouchListener(new p72((byte) 22));
        nj6 nj6Var = new nj6(context, null);
        this.p1 = nj6Var;
        nj6Var.setLines(1);
        this.p1.setSingleLine(true);
        hrd.X(this.p1, fqd.d5, this.K0);
        this.p1.setTextSize(1, 20.0f);
        hrd.G(this.p1, fqd.e5, this.K0);
        this.p1.setEllipsize(TextUtils.TruncateAt.END);
        this.p1.setPadding(an.M(18.0f), an.M(6.0f), an.M(18.0f), an.M(6.0f));
        this.p1.setGravity(16);
        this.p1.setTypeface(an.o());
        this.b.addView(this.p1, hyg.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        t7 t7Var = new t7(context, null, 0, fqd.u0(fqd.sj, this.K0), false, this.K0);
        this.q1 = t7Var;
        t7Var.setLongClickEnabled(false);
        this.q1.setSubMenuOpenSide(2);
        this.q1.setIcon(R.drawable.ic_ab_other);
        t7 t7Var2 = this.q1;
        int i3 = fqd.wj;
        hrd.R(t7Var2, fqd.d0(fqd.u0(i3, this.K0), 1, -1), null, hrd.M(i3), this.K0);
        this.b.addView(this.q1, hyg.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        this.q1.e(1, R.drawable.msg_share, oo6.M0(2131744299, null));
        this.q1.e(2, R.drawable.msg_link, oo6.M0(2131751685, null));
        this.q1.setOnClickListener(new nmb(this, (byte) 1));
        this.q1.setDelegate(new omb(this));
        this.q1.setContentDescription(oo6.M0(2131754834, null));
        this.q1.setVisibility(this.O1 != null ? 0 : 8);
        this.D1.addView(new RadialProgressView(context, null), hyg.e(-2, -2, 17));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, an.i1(), 83);
        layoutParams2.bottomMargin = an.M(48.0f);
        View view2 = new View(context);
        viewArr[1] = view2;
        hrd.h(i2, this.K0, view2);
        this.b.addView(viewArr[1], layoutParams2);
        ip ipVar = new ip(context, false, false, false);
        this.s1 = ipVar;
        int i4 = fqd.b5;
        int u0 = fqd.u0(i4, this.K0);
        int i5 = fqd.c6;
        f3a e0 = fqd.e0(u0, fqd.u0(i5, this.K0));
        drd M = hrd.M(i4);
        drd M2 = hrd.M(i5);
        bqd bqdVar = this.K0;
        ipVar.setBackground(e0);
        hrd.j(ipVar, e0, M, M2, bqdVar);
        ip ipVar2 = this.s1;
        int i6 = fqd.h5;
        this.d2 = i6;
        hrd.U(ipVar2, i6, this.K0);
        this.s1.setTextSize(an.M(14.0f));
        this.s1.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        this.s1.setTypeface(an.o());
        this.s1.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        this.u1 = frameLayout;
        frameLayout.addView(this.s1, hyg.c(48.0f, -1));
        this.b.addView(this.u1, hyg.e(-1, -2, 83));
        n09 n09Var = new n09(an.M(24.0f), this.K0, context, false);
        this.t1 = n09Var;
        n09Var.setIcon(R.raw.unlock_icon);
        this.t1.setVisibility(4);
        this.b.addView(this.t1, hyg.d(-1, 48.0f, 87, 8.0f, 0.0f, 8.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v1 = frameLayout2;
        frameLayout2.setVisibility(8);
        this.v1.setSoundEffectsEnabled(false);
        this.b.addView(this.v1, hyg.c(-1.0f, -1));
        this.v1.setOnClickListener(new nmb(this, (byte) 2));
        vg0 vg0Var = new vg0(context);
        this.y1 = vg0Var;
        vg0Var.setAspectFit(true);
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
        hrd.X(this.w1, i6, this.K0);
        hrd.R(this.w1, fqd.e0(fqd.u0(i4, this.K0), fqd.u0(i5, this.K0)), hrd.M(i4), hrd.M(i5), this.K0);
        this.w1.setGravity(17);
        this.w1.setPadding(an.M(29.0f), 0, an.M(29.0f), 0);
        this.w1.setTypeface(an.o());
        this.v1.addView(this.w1, hyg.e(-1, 48, 83));
        this.w1.setOnClickListener(new nmb(this, (byte) 3));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, an.i1(), 83);
        layoutParams3.bottomMargin = an.M(48.0f);
        View view3 = new View(context);
        this.x1 = view3;
        hrd.h(i2, this.K0, view3);
        this.v1.addView(this.x1, layoutParams3);
        q28.e().b(this, q28.r4);
        if (this.Q1 != null) {
            q28.f(this.a).b(this, q28.W1);
            q28.f(this.a).b(this, q28.X1);
        }
        q28.f(this.a).b(this, q28.z0);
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
            c57 e0 = c57.e0(this.a);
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
                z6d z6dVar = new z6d();
                z6dVar.stickerset = this.O1;
                ConnectionsManager.getInstance(this.a).sendRequest(z6dVar, new z2b(this, e0, (byte) 9));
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

    public final void I0(qoa qoaVar) {
        int indexOf = this.R1.indexOf(qoaVar);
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
            animatorSetArr[i].addListener(new y5(this, i, z));
            animatorSetArr[i].start();
        }
    }

    public final void K0(View.OnClickListener onClickListener, String str, int i) {
        L0(onClickListener, str, i, -1, -1);
    }

    public final void L0(View.OnClickListener onClickListener, String str, int i, int i2, int i3) {
        if (i >= 0) {
            ip ipVar = this.s1;
            this.d2 = i;
            hrd.U(ipVar, i, this.K0);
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
            ip ipVar2 = this.s1;
            int i4 = fqd.b5;
            int u0 = fqd.u0(i4, this.K0);
            int i5 = fqd.k7;
            hrd.R(ipVar2, fqd.e0(u0, fqd.q1(0.1f, fqd.u0(i5, this.K0))), hrd.M(i4), hrd.K(0.1f, i5), this.K0);
            this.u1.setBackgroundColor(0);
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            int M = an.M(48.0f);
            marginLayoutParams2.bottomMargin = M;
            marginLayoutParams3.bottomMargin = M;
            marginLayoutParams4.bottomMargin = M;
            if (this.s1.getAlpha() < 1.0f) {
                g09.u(this.s1.animate().alpha(1.0f), c93.h, 240L);
            }
        } else {
            ip ipVar3 = this.s1;
            int M2 = an.M(24.0f);
            int u02 = fqd.u0(i2, this.K0);
            int u03 = fqd.u0(i3, this.K0);
            hrd.R(ipVar3, fqd.h0(M2, M2, M2, M2, u02, u03, u03), hrd.M(i2), hrd.M(i3), this.K0);
            hrd.h(fqd.b5, this.K0, this.u1);
            int M3 = an.M(8.0f);
            marginLayoutParams.bottomMargin = M3;
            marginLayoutParams.rightMargin = M3;
            marginLayoutParams.topMargin = M3;
            marginLayoutParams.leftMargin = M3;
            int M4 = an.M(64.0f);
            marginLayoutParams2.bottomMargin = M4;
            marginLayoutParams3.bottomMargin = M4;
            marginLayoutParams4.bottomMargin = M4;
            if (this.s1.getAlpha() < 1.0f) {
                g09.u(this.s1.animate().alpha(1.0f), c93.h, 240L);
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

    @Override // d01
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 20);
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.t0};
        int i = fqd.b5;
        arrayList.add(new jrd(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (ird) null, i));
        arrayList.add(new jrd(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.rj));
        if (this.m1.r.P1 != null) {
            og4.a(arrayList, k30Var);
        }
        arrayList.add(new jrd(this.q1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.wj));
        arrayList.add(new jrd(this.s1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        ip ipVar = this.s1;
        int i2 = fqd.c6;
        arrayList.add(new jrd(ipVar, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.s1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, this.d2));
        arrayList.add(new jrd(this.w1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.w1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        return arrayList;
    }

    public final void N0(boolean z) {
        this.m1.getClass();
        this.p1.setHighlightColor(fqd.u0(fqd.f5, this.K0));
        this.v1.setBackgroundColor(fqd.u0(fqd.b5, this.K0) & (-536870913));
        this.q1.setIconColor(fqd.u0(fqd.sj, this.K0));
        this.q1.O(fqd.u0(fqd.y8, this.K0), false);
        this.q1.O(fqd.u0(fqd.z8, this.K0), true);
        this.q1.setPopupItemsSelectorColor(fqd.u0(fqd.C5, this.K0));
        this.q1.I(fqd.u0(fqd.A8, this.K0));
        if (this.r1 != null) {
            int u0 = fqd.u0(fqd.k7, this.K0);
            this.r1.d(u0, u0);
            this.r1.setSelectorColor(fqd.q1(0.1f, u0));
            if (this.r1.getRightIcon() != null && u0 != this.n2) {
                this.n2 = u0;
                this.r1.getRightIcon().setColorFilter(u0);
            }
        }
        if (z) {
            if (fqd.g1() && this.m2 == null) {
                ArrayList N = N();
                this.m2 = N;
                int size = N.size();
                for (int i = 0; i < size; i++) {
                    ((jrd) this.m2.get(i)).g = null;
                }
            }
            int size2 = this.m2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                jrd jrdVar = (jrd) this.m2.get(i2);
                jrdVar.e(fqd.u0(jrdVar.e, this.K0), false, false);
            }
        }
        if (fqd.g1() || this.m2 == null) {
            return;
        }
        this.m2 = null;
    }

    public final void O0() {
        if (this.b == null || aee.h(this.a).p()) {
            return;
        }
        hh7.g4(this.L1);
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
                K0(new nmb(this, b), oo6.M0(2131751964, null), fqd.h5);
                return;
            }
            nj6 nj6Var = this.p1;
            ArrayList arrayList4 = this.R1;
            nj6Var.setText(oo6.G(arrayList4 != null ? arrayList4.size() : arrayList3.size(), "Stickers", new Object[0]));
            HashMap hashMap = this.S1;
            if (hashMap != null && !hashMap.isEmpty()) {
                K0(null, oo6.M0(2131748871, null), fqd.k5);
                this.s1.setEnabled(false);
                return;
            } else {
                nmb nmbVar = new nmb(this, (byte) 14);
                ArrayList arrayList5 = this.R1;
                K0(nmbVar, oo6.a0("ImportStickers", null, 2131748884, oo6.G(arrayList5 != null ? arrayList5.size() : arrayList3.size(), "Stickers", new Object[0])), fqd.h5);
                this.s1.setEnabled(true);
                return;
            }
        }
        CharSequence m = o24.m(this.L1.set.title, this.p1.getPaint().getFontMetricsInt(), false, null, 0);
        byte b2 = 4;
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
                spannableStringBuilder.setSpan(new pk(b2, this, m.subSequence(start + 1, end).toString()), start, end, 0);
            }
            if (spannableStringBuilder != null) {
                m = spannableStringBuilder;
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        this.p1.setText(m);
        if (G0()) {
            int measuredWidth = this.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = an.q.x;
            }
            this.m1.d = Math.max(1, measuredWidth / an.M(an.S1() ? 60.0f : 45.0f));
        } else {
            this.m1.d = 5;
        }
        this.F1.x1(this.m1.d);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.L1;
        if (tL_messages_stickerSet2 == null || (stickerSet7 = tL_messages_stickerSet2.set) == null || !stickerSet7.emojis || aee.h(this.a).p() || this.W1 != null) {
            this.t1.setVisibility(4);
        } else if (this.L1.documents != null) {
            for (int i2 = 0; i2 < this.L1.documents.size(); i2++) {
                if (!hh7.y3(this.L1.documents.get(i2))) {
                    this.t1.setVisibility(0);
                    this.s1.setBackground(null);
                    K0(null, null, -1);
                    this.t1.b(oo6.M0(2131743314, null), new nmb(this, (byte) 8), false);
                    return;
                }
            }
        }
        c57 e0 = c57.e0(this.a);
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
        ip5 ip5Var = this.W1;
        if (ip5Var != null) {
            nmb nmbVar2 = new nmb(this, (byte) 9);
            boolean z3 = ip5Var.c.R;
            boolean z4 = ip5Var.a;
            String M0 = z3 ? oo6.M0(z4 ? 2131745874 : 2131745100, null) : oo6.M0(z4 ? 2131745873 : 2131745099, null);
            boolean z5 = this.W1.a;
            L0(nmbVar2, M0, z5 ? fqd.k7 : fqd.Bi, !z5 ? fqd.xi : -1, z5 ? -1 : fqd.zi);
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
                G2 = oo6.G(arrayList6 == null ? 0 : arrayList6.size(), "AddManyMasksCount", new Object[0]);
            } else if (tL_messages_stickerSet5 == null || (stickerSet2 = tL_messages_stickerSet5.set) == null || !stickerSet2.emojis) {
                G2 = oo6.G((tL_messages_stickerSet5 == null || (arrayList2 = tL_messages_stickerSet5.documents) == null) ? 0 : arrayList2.size(), "AddManyStickersCount", new Object[0]);
            } else {
                ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet5.documents;
                G2 = oo6.G(arrayList7 == null ? 0 : arrayList7.size(), "AddManyEmojiCount", new Object[0]);
            }
            L0(new nmb(this, (byte) 10), G2, fqd.Bi, fqd.xi, fqd.zi);
        } else {
            TLRPC.StickerSet stickerSet8 = tL_messages_stickerSet5.set;
            boolean z6 = stickerSet8.creator;
            if (z6) {
                G = oo6.M0(this.K1 ? 2131751277 : 2131751144, null);
            } else if (stickerSet8.masks) {
                G = oo6.G(tL_messages_stickerSet5.documents.size(), "RemoveManyMasksCount", new Object[0]);
            } else {
                boolean z7 = stickerSet8.emojis;
                ArrayList<TLRPC.Document> arrayList8 = tL_messages_stickerSet5.documents;
                G = z7 ? oo6.G(arrayList8.size(), "RemoveManyEmojiCount", new Object[0]) : oo6.G(arrayList8.size(), "RemoveManyStickersCount", new Object[0]);
            }
            String str = G;
            if (z6) {
                L0(new nmb(this, (byte) 11), str, fqd.Bi, fqd.xi, fqd.zi);
            } else if (this.L1.set.official) {
                K0(new nmb(this, (byte) 12), str, fqd.k7);
            } else {
                K0(new nmb(this, (byte) 13), str, fqd.k7);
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
        Point point = an.q;
        int min = (int) ((Math.min(point.x, point.y) / 2) / an.p);
        if (this.Q1 != null) {
            this.w1.setText(oo6.M0(2131748870, null));
            hrd.X(this.w1, fqd.k7, this.K0);
            float f = min;
            this.y1.setLayoutParams(hyg.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(hyg.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
            return;
        }
        if (this.U1 == null || ((tL_messages_stickerSet = this.L1) != null && tL_messages_stickerSet.set.masks)) {
            this.w1.setText(oo6.M0(2131751964, null));
            this.y1.setLayoutParams(hyg.e(min, min, 17));
            this.z1.setLayoutParams(hyg.e(min, min, 17));
            this.w1.setVisibility(8);
            this.x1.setVisibility(8);
            return;
        }
        this.w1.setText(oo6.M0(2131745145, null));
        float f2 = min;
        this.y1.setLayoutParams(hyg.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.z1.setLayoutParams(hyg.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.w1.setVisibility(0);
        this.x1.setVisibility(0);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            uca ucaVar = this.l1;
            if (ucaVar != null) {
                int childCount = ucaVar.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    this.l1.getChildAt(i3).invalidate();
                }
                return;
            }
            return;
        }
        if (i == q28.W1) {
            HashMap hashMap = this.S1;
            if (hashMap != null) {
                String str = (String) objArr[0];
                qoa qoaVar = (qoa) hashMap.get(str);
                if (qoaVar != null) {
                    qoaVar.a(this.a, (TLRPC.InputFile) objArr[1], new hxa((Object) this, (Object) str, (Object) qoaVar, (byte) 24));
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.X1) {
            HashMap hashMap2 = this.S1;
            if (hashMap2 != null) {
                qoa qoaVar2 = (qoa) hashMap2.remove((String) objArr[0]);
                if (qoaVar2 != null) {
                    I0(qoaVar2);
                }
                if (this.S1.isEmpty()) {
                    P0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.z0) {
            if (this.O1 != null) {
                c57 e0 = c57.e0(this.a);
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

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public void dismiss() {
        super.dismiss();
        this.e2.p(false);
        Runnable runnable = this.l2;
        if (runnable != null) {
            runnable.run();
        }
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        q28.e().n(this, q28.r4);
        if (this.Q1 != null) {
            ArrayList arrayList = this.R1;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    qoa qoaVar = (qoa) this.R1.get(i);
                    if (!qoaVar.c) {
                        gk4.I(this.a).b(qoaVar.a, false);
                    }
                    if (qoaVar.e) {
                        new File(qoaVar.a).delete();
                    }
                }
            }
            q28.f(this.a).n(this, q28.W1);
            q28.f(this.a).n(this, q28.X1);
        }
        q28.f(this.a).n(this, q28.z0);
        q28.e().k(q28.m1, 4);
    }

    @Override // d01, si0
    public final void m(Runnable runnable) {
        this.l2 = runnable;
    }

    @Override // d01
    public final void m0() {
        super.m0();
        N0(false);
        try {
            int u0 = fqd.u0(fqd.b5, this.K0);
            if (this.t0 != null && u0 != this.o2) {
                this.o2 = u0;
                p0(u0);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        if (g13.e().E) {
            g13.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // d01, android.app.Dialog
    public final void onStart() {
        super.onStart();
        p51.a((FrameLayout) this.b, new i00(this, (byte) 23));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        p51.h((FrameLayout) this.b);
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        q28.e().k(q28.l1, 4);
    }

    @Override // d01
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A8));
        hashSet.add(Integer.valueOf(fqd.C5));
        hashSet.add(Integer.valueOf(fqd.z8));
        hashSet.add(Integer.valueOf(fqd.y8));
        hashSet.add(Integer.valueOf(fqd.sj));
        hashSet.add(Integer.valueOf(fqd.f5));
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final void z0() {
        if (this.L1 != null) {
            TLRPC.TL_messages_stickerSet y0 = wp7.w1(this.a).y0(this.L1);
            this.L1 = y0;
            if (y0 == null) {
                dismiss();
            }
        }
    }

    public cnb(Context context, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(1, (bqd) null, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new dr((byte) 9);
        this.f2 = new rmb(this);
        D();
        this.G1 = (Activity) context;
        this.Q1 = arrayList;
        this.T1 = str;
        Utilities.e.b(new hxa((Object) this, (Object) arrayList, (Object) arrayList2, (byte) 22));
        F0(context);
    }

    public cnb(Context context, e eVar, TLRPC.InputStickerSet inputStickerSet, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, zmb zmbVar, bqd bqdVar) {
        super(1, bqdVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new dr((byte) 9);
        this.f2 = new rmb(this);
        D();
        this.U1 = zmbVar;
        this.O1 = inputStickerSet;
        this.L1 = tL_messages_stickerSet;
        this.E1 = eVar;
        H0();
        F0(context);
    }
}

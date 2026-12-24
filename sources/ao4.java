// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tlgen.TLMethod_chatlists_deleteExportedInvite;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class ao4 extends FrameLayout implements e8c {
    public TL_chatlists.TL_exportedChatlistInvite H;
    public final e a;
    public final int b;
    public final int c;
    public final Drawable d;
    public final Drawable e;
    public final kp f;
    public final kp h;
    public final Paint n;
    public final Paint r;
    public float s;
    public boolean w;
    public ValueAnimator x;
    public String y;

    public ao4(Context context, e eVar, int i, int i2) {
        super(context);
        this.a = eVar;
        this.b = i;
        this.c = i2;
        setImportantForAccessibility(1);
        kp kpVar = new kp(context, true, true, false);
        this.f = kpVar;
        kpVar.setTextSize(cn.M(15.66f));
        n9c.U(kpVar, l8c.A6, null);
        kpVar.setGravity(xo6.a0 ? 5 : 3);
        kpVar.setEllipsizeByGradient(true);
        boolean z = xo6.a0;
        addView(kpVar, mgf.d(-1, 20.0f, 55, z ? 56.0f : 64.0f, 10.33f, z ? 64.0f : 56.0f, 0.0f));
        kp kpVar2 = new kp(context, false, false, false);
        this.h = kpVar2;
        kpVar2.setTextSize(cn.M(13.0f));
        n9c.U(kpVar2, l8c.t6, null);
        kpVar2.setGravity(xo6.a0 ? 5 : 3);
        boolean z2 = xo6.a0;
        addView(kpVar2, mgf.d(-1, 16.0f, 55, z2 ? 56.0f : 64.0f, 33.33f, z2 ? 64.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ic_ab_other));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = l8c.c6;
        l4a d0 = l8c.d0(l8c.v0(null, i3, false), 1, -1);
        j9c M = n9c.M(i3);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, null);
        int i4 = l8c.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView, i4, null, mode);
        imageView.setOnClickListener(new xk3(this, (byte) 16));
        imageView.setContentDescription(xo6.M0(2131754834, null));
        boolean z3 = xo6.a0;
        addView(imageView, mgf.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 8.0f : 4.0f, 4.0f, z3 ? 4.0f : 8.0f, 4.0f));
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(l8c.v0(null, l8c.xi, false));
        Paint paint2 = new Paint();
        this.r = paint2;
        paint2.setColor(l8c.v0(null, l8c.fk, false));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_link_1).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_link_2).mutate();
        this.e = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        setWillNotDraw(false);
    }

    public final void a() {
        String str = this.y;
        String substring = str == null ? null : str.substring(str.lastIndexOf(47) + 1);
        if (substring == null) {
            return;
        }
        TLMethod_chatlists_deleteExportedInvite tLMethod_chatlists_deleteExportedInvite = new TLMethod_chatlists_deleteExportedInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tLMethod_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = this.c;
        tLMethod_chatlists_deleteExportedInvite.slug = substring;
        zn4 zn4Var = new zn4(this, (byte) 2);
        ConnectionsManager.getInstance(this.b).sendRequest(tLMethod_chatlists_deleteExportedInvite, new q34(this, zn4Var, (byte) 4));
        cn.h3(zn4Var, 150L);
    }

    public abstract void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite);

    public void c() {
        e eVar = this.a;
        if (eVar instanceof go4) {
            ew ewVar = ((go4) eVar).a;
            g76 K = g76.K(eVar, this);
            K.Z(ewVar.c1(this, false));
            K.b(R.drawable.msg_qrcode, xo6.M0(2131750353, null), new zn4(this, (byte) 0), false);
            K.b(R.drawable.msg_delete, xo6.M0(2131751457, null), new zn4(this, (byte) 1), true);
            if (xo6.a0) {
                K.i = (byte) 3;
            }
            K.c0();
        }
    }

    public final void d() {
        if (this.y == null) {
            return;
        }
        cg9 cg9Var = new cg9(getContext(), xo6.M0(2131748809, null), this.y, xo6.M0(2131746067, null), false);
        cg9Var.z0();
        cg9Var.show();
    }

    public final void e(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite, boolean z) {
        boolean z2 = this.H == tL_exportedChatlistInvite;
        this.H = tL_exportedChatlistInvite;
        String str = tL_exportedChatlistInvite.url;
        this.y = str;
        if (str.startsWith("http://")) {
            str = str.substring(7);
        }
        if (str.startsWith("https://")) {
            str = str.substring(8);
        }
        boolean isEmpty = TextUtils.isEmpty(tL_exportedChatlistInvite.title);
        kp kpVar = this.f;
        if (isEmpty) {
            kpVar.c(str, z2, true);
        } else {
            kpVar.c(tL_exportedChatlistInvite.title, z2, true);
        }
        this.h.c(xo6.G(tL_exportedChatlistInvite.peers.size(), "FilterInviteChats", new Object[0]), z2, true);
        if (this.w != z) {
            this.w = z;
            invalidate();
        }
        boolean z3 = tL_exportedChatlistInvite.revoked;
        if ((z3 ? 1.0f : 0.0f) != this.s) {
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.x = null;
            }
            if (!z2) {
                this.s = z3 ? 1.0f : 0.0f;
                invalidate();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, z3 ? 1.0f : 0.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new nh4((Object) this, (byte) 5));
            this.x.addListener(new a8((byte) 29, (Object) this, z3));
            this.x.setInterpolator(m93.h);
            this.x.setDuration(350L);
            this.x.start();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = xo6.a0 ? getMeasuredWidth() - cn.M(32.0f) : cn.M(32.0f);
        float f = measuredWidth;
        canvas.drawCircle(f, getMeasuredHeight() / 2.0f, cn.M(16.0f), this.n);
        if (this.s > 0.0f) {
            canvas.drawCircle(f, getMeasuredHeight() / 2.0f, cn.M(16.0f) * this.s, this.r);
        }
        float f2 = this.s;
        if (f2 < 1.0f) {
            Drawable drawable = this.d;
            drawable.setAlpha((int) ((1.0f - f2) * 255.0f));
            drawable.setBounds(measuredWidth - cn.M(14.0f), (getMeasuredHeight() / 2) - cn.M(14.0f), cn.M(14.0f) + measuredWidth, cn.M(14.0f) + (getMeasuredHeight() / 2));
            drawable.draw(canvas);
        }
        float f3 = this.s;
        if (f3 > 0.0f) {
            Drawable drawable2 = this.e;
            drawable2.setAlpha((int) (f3 * 255.0f));
            drawable2.setBounds(measuredWidth - cn.M(14.0f), (getMeasuredHeight() / 2) - cn.M(14.0f), cn.M(14.0f) + measuredWidth, cn.M(14.0f) + (getMeasuredHeight() / 2));
            drawable2.draw(canvas);
        }
        if (this.w) {
            canvas.drawRect(xo6.a0 ? 0.0f : cn.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(64.0f) : 0), getMeasuredHeight(), l8c.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.H;
        String str = "";
        StringBuilder sb = new StringBuilder((tL_exportedChatlistInvite == null || TextUtils.isEmpty(tL_exportedChatlistInvite.title)) ? "" : y50.k(new StringBuilder(), this.H.title, "\n "));
        sb.append(xo6.M0(2131748788, null));
        sb.append(", ");
        sb.append((Object) this.h.getText());
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2 = this.H;
        if (tL_exportedChatlistInvite2 != null && TextUtils.isEmpty(tL_exportedChatlistInvite2.title)) {
            str = "\n\n" + this.H.url;
        }
        sb.append(str);
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.n.setColor(l8c.v0(null, l8c.xi, false));
            this.r.setColor(l8c.v0(null, l8c.fk, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}

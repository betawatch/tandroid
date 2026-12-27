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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class tn4 extends FrameLayout implements hrd {
    public TL_chatlists.TL_exportedChatlistInvite H;
    public final e a;
    public final int b;
    public final int c;
    public final Drawable d;
    public final Drawable e;
    public final ip f;
    public final ip h;
    public final Paint n;
    public final Paint r;
    public float s;
    public boolean w;
    public ValueAnimator x;
    public String y;

    public tn4(Context context, e eVar, int i, int i2) {
        super(context);
        this.a = eVar;
        this.b = i;
        this.c = i2;
        setImportantForAccessibility(1);
        ip ipVar = new ip(context, true, true, false);
        this.f = ipVar;
        ipVar.setTextSize(an.M(15.66f));
        qsd.U(ipVar, ord.A6, null);
        ipVar.setGravity(qo6.a0 ? 5 : 3);
        ipVar.setEllipsizeByGradient(true);
        boolean z = qo6.a0;
        addView(ipVar, tzg.d(-1, 20.0f, 55, z ? 56.0f : 64.0f, 10.33f, z ? 64.0f : 56.0f, 0.0f));
        ip ipVar2 = new ip(context, false, false, false);
        this.h = ipVar2;
        ipVar2.setTextSize(an.M(13.0f));
        qsd.U(ipVar2, ord.t6, null);
        ipVar2.setGravity(qo6.a0 ? 5 : 3);
        boolean z2 = qo6.a0;
        addView(ipVar2, tzg.d(-1, 16.0f, 55, z2 ? 56.0f : 64.0f, 33.33f, z2 ? 64.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ic_ab_other));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = ord.c6;
        e4a d0 = ord.d0(ord.v0(null, i3, false), 1, -1);
        msd M = qsd.M(i3);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, null);
        int i4 = ord.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView, i4, null, mode);
        imageView.setOnClickListener(new pk3(this, (byte) 16));
        imageView.setContentDescription(qo6.M0(2131754834, null));
        boolean z3 = qo6.a0;
        addView(imageView, tzg.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 8.0f : 4.0f, 4.0f, z3 ? 4.0f : 8.0f, 4.0f));
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(ord.v0(null, ord.xi, false));
        Paint paint2 = new Paint();
        this.r = paint2;
        paint2.setColor(ord.v0(null, ord.fk, false));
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
        d0d d0dVar = new d0d();
        a4c a4cVar = new a4c();
        d0dVar.chatlist = a4cVar;
        a4cVar.filter_id = this.c;
        d0dVar.slug = substring;
        sn4 sn4Var = new sn4(this, (byte) 2);
        ConnectionsManager.getInstance(this.b).sendRequest(d0dVar, new l34(this, sn4Var, (byte) 4));
        an.i3(sn4Var, 150L);
    }

    public abstract void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite);

    public void c() {
        e eVar = this.a;
        if (eVar instanceof zn4) {
            cw cwVar = ((zn4) eVar).a;
            y66 K = y66.K(eVar, this);
            K.Z(cwVar.c1(this, false));
            K.b(R.drawable.msg_qrcode, qo6.M0(2131750352, null), new sn4(this, (byte) 0), false);
            K.b(R.drawable.msg_delete, qo6.M0(2131751457, null), new sn4(this, (byte) 1), true);
            if (qo6.a0) {
                K.i = (byte) 3;
            }
            K.c0();
        }
    }

    public final void d() {
        if (this.y == null) {
            return;
        }
        zf9 zf9Var = new zf9(getContext(), qo6.M0(2131748812, null), this.y, qo6.M0(2131746070, null), false);
        zf9Var.z0();
        zf9Var.show();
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
        ip ipVar = this.f;
        if (isEmpty) {
            ipVar.c(str, z2, true);
        } else {
            ipVar.c(tL_exportedChatlistInvite.title, z2, true);
        }
        this.h.c(qo6.G(tL_exportedChatlistInvite.peers.size(), "FilterInviteChats", new Object[0]), z2, true);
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
            ofFloat.addUpdateListener(new gh4((Object) this, (byte) 5));
            this.x.addListener(new a8((byte) 29, (Object) this, z3));
            this.x.setInterpolator(d93.h);
            this.x.setDuration(350L);
            this.x.start();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = qo6.a0 ? getMeasuredWidth() - an.M(32.0f) : an.M(32.0f);
        float f = measuredWidth;
        canvas.drawCircle(f, getMeasuredHeight() / 2.0f, an.M(16.0f), this.n);
        if (this.s > 0.0f) {
            canvas.drawCircle(f, getMeasuredHeight() / 2.0f, an.M(16.0f) * this.s, this.r);
        }
        float f2 = this.s;
        if (f2 < 1.0f) {
            Drawable drawable = this.d;
            drawable.setAlpha((int) ((1.0f - f2) * 255.0f));
            drawable.setBounds(measuredWidth - an.M(14.0f), (getMeasuredHeight() / 2) - an.M(14.0f), an.M(14.0f) + measuredWidth, an.M(14.0f) + (getMeasuredHeight() / 2));
            drawable.draw(canvas);
        }
        float f3 = this.s;
        if (f3 > 0.0f) {
            Drawable drawable2 = this.e;
            drawable2.setAlpha((int) (f3 * 255.0f));
            drawable2.setBounds(measuredWidth - an.M(14.0f), (getMeasuredHeight() / 2) - an.M(14.0f), an.M(14.0f) + measuredWidth, an.M(14.0f) + (getMeasuredHeight() / 2));
            drawable2.draw(canvas);
        }
        if (this.w) {
            canvas.drawRect(qo6.a0 ? 0.0f : an.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(64.0f) : 0), getMeasuredHeight(), ord.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.H;
        String str = "";
        StringBuilder sb = new StringBuilder((tL_exportedChatlistInvite == null || TextUtils.isEmpty(tL_exportedChatlistInvite.title)) ? "" : w50.k(new StringBuilder(), this.H.title, "\n "));
        sb.append(qo6.M0(2131748791, null));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(60.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.n.setColor(ord.v0(null, ord.xi, false));
            this.r.setColor(ord.v0(null, ord.fk, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}

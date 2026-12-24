// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class o87 extends Dialog {
    public final n87 E;
    public final /* synthetic */ p87 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final y39 h;
    public final l87 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public mf0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o87(p87 p87Var, Activity activity, bi9 bi9Var, k0c k0cVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.F = p87Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        n87 n87Var = new n87(this, getContext());
        this.E = n87Var;
        final byte b = 1;
        setCancelable(true);
        n87Var.setVisibility(4);
        int i = p0c.A8;
        e eVar = p87Var.g;
        p0c.u0(i, eVar.getResourceProvider());
        r1c.x(n87Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(n87Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, k0cVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        r1c.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        n87Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        l87 l87Var = new l87(getContext());
        this.n = l87Var;
        y39 y39Var = new y39(activity, eVar.getActionBar(), bi9Var, l87Var);
        this.h = y39Var;
        y39Var.setCreateThumbFromParent(true);
        n87Var.addView(y39Var);
        l87Var.setProfileGalleryView(y39Var);
        n87Var.addView(l87Var);
        textView.setMaxLines(1);
        r1c.X(textView, p0c.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(bm.o());
        n87Var.addView(textView);
        r1c.X(textView2, p0c.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        n87Var.addView(textView2);
        c8 c8Var = new c8(0, k0cVar, activity, true, false);
        int i2 = p0c.y8;
        int i3 = p0c.z8;
        c8Var.c(i2, i3);
        int i4 = p0c.C5;
        c8Var.i(1.0f, i4);
        c8Var.k(wi6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: k87
            public final /* synthetic */ o87 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                o87 o87Var = this.b;
                switch (b3) {
                    case 0:
                        p87 p87Var2 = o87Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = o87Var.r;
                        if (tL_chatInviteImporter != null) {
                            p87Var2.d(tL_chatInviteImporter, true);
                        }
                        p87Var2.s.e(false);
                        p87Var2.r = null;
                        break;
                    case 1:
                        o87Var.d();
                        break;
                    default:
                        p87 p87Var3 = o87Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = o87Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            p87Var3.d(tL_chatInviteImporter2, false);
                        }
                        p87Var3.s.e(false);
                        p87Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, k0cVar, activity, false, false);
        c8Var2.c(i2, i3);
        c8Var2.i(1.0f, i4);
        c8Var2.k(wi6.M0(2131745185, null), R.drawable.msg_msgbubble3, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: k87
            public final /* synthetic */ o87 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                o87 o87Var = this.b;
                switch (b3) {
                    case 0:
                        p87 p87Var2 = o87Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = o87Var.r;
                        if (tL_chatInviteImporter != null) {
                            p87Var2.d(tL_chatInviteImporter, true);
                        }
                        p87Var2.s.e(false);
                        p87Var2.r = null;
                        break;
                    case 1:
                        o87Var.d();
                        break;
                    default:
                        p87 p87Var3 = o87Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = o87Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            p87Var3.d(tL_chatInviteImporter2, false);
                        }
                        p87Var3.s.e(false);
                        p87Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, k0cVar, activity, false, true);
        c8Var3.c(p0c.k7, p0c.j7);
        c8Var3.i(1.0f, i4);
        c8Var3.k(wi6.M0(2131751324, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: k87
            public final /* synthetic */ o87 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                o87 o87Var = this.b;
                switch (b32) {
                    case 0:
                        p87 p87Var2 = o87Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = o87Var.r;
                        if (tL_chatInviteImporter != null) {
                            p87Var2.d(tL_chatInviteImporter, true);
                        }
                        p87Var2.s.e(false);
                        p87Var2.r = null;
                        break;
                    case 1:
                        o87Var.d();
                        break;
                    default:
                        p87 p87Var3 = o87Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = o87Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            p87Var3.d(tL_chatInviteImporter2, false);
                        }
                        p87Var3.s.e(false);
                        p87Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + bm.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + bm.M(4.0f);
        }
        return this.f.getMeasuredHeight() + bm.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        p87 p87Var = this.F;
        e eVar = p87Var.g;
        if (this.r != null) {
            p87Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new zv1(bundle));
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        e(false);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int[] iArr = new int[2];
        this.w.getLocationOnScreen(iArr);
        float f = 1.0f;
        y39 y39Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / y39Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (y39Var.getLeft() + ((int) ((y39Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (y39Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new j87(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new m87(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(a73.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : xw7.d4;
        Resources resources = getContext().getResources();
        n87 n87Var = this.E;
        int measuredWidth = (int) (n87Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (n87Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).O().getView().draw(canvas);
        canvas.drawColor(fp2.p(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / xw7.J2));
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources, createBitmap);
        this.x = bitmapDrawable2;
        bitmapDrawable2.setAlpha(alpha);
        getWindow().setBackgroundDrawable(this.x);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setWindowAnimations(R.style.DialogNoAnimation);
        setContentView(this.E, new ViewGroup.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.gravity = 51;
        attributes.flags = i | (-2147417856);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        getWindow().setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        bm.h3(new v86(this, (byte) 27), 80L);
    }
}

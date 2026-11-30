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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h27 extends Dialog {
    public final g27 E;
    public final /* synthetic */ i27 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final kv8 h;
    public final e27 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public de0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h27(i27 i27Var, Activity activity, l99 l99Var, kqb kqbVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.F = i27Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        g27 g27Var = new g27(this, getContext());
        this.E = g27Var;
        final byte b = 1;
        setCancelable(true);
        g27Var.setVisibility(4);
        int i = pqb.G8;
        e eVar = i27Var.g;
        pqb.v0(i, eVar.getResourceProvider());
        nrb.x(g27Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(g27Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, kqbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        nrb.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        g27Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        e27 e27Var = new e27(getContext());
        this.n = e27Var;
        kv8 kv8Var = new kv8(activity, eVar.getActionBar(), l99Var, e27Var);
        this.h = kv8Var;
        kv8Var.setCreateThumbFromParent(true);
        g27Var.addView(kv8Var);
        e27Var.setProfileGalleryView(kv8Var);
        g27Var.addView(e27Var);
        textView.setMaxLines(1);
        nrb.X(textView, pqb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(gl.o());
        g27Var.addView(textView);
        nrb.X(textView2, pqb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        g27Var.addView(textView2);
        a8 a8Var = new a8(0, kqbVar, activity, true, false);
        int i2 = pqb.E8;
        int i3 = pqb.F8;
        a8Var.c(i2, i3);
        int i4 = pqb.I5;
        a8Var.h(1.0f, i4);
        a8Var.j(sc6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: d27
            public final /* synthetic */ h27 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                h27 h27Var = this.b;
                switch (b3) {
                    case 0:
                        i27 i27Var2 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h27Var.r;
                        if (tL_chatInviteImporter != null) {
                            i27Var2.d(tL_chatInviteImporter, true);
                        }
                        i27Var2.s.e(false);
                        i27Var2.r = null;
                        break;
                    case 1:
                        h27Var.d();
                        break;
                    default:
                        i27 i27Var3 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h27Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            i27Var3.d(tL_chatInviteImporter2, false);
                        }
                        i27Var3.s.e(false);
                        i27Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, kqbVar, activity, false, false);
        a8Var2.c(i2, i3);
        a8Var2.h(1.0f, i4);
        a8Var2.j(sc6.M0(2131745321, null), R.drawable.msg_msgbubble3, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: d27
            public final /* synthetic */ h27 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                h27 h27Var = this.b;
                switch (b3) {
                    case 0:
                        i27 i27Var2 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h27Var.r;
                        if (tL_chatInviteImporter != null) {
                            i27Var2.d(tL_chatInviteImporter, true);
                        }
                        i27Var2.s.e(false);
                        i27Var2.r = null;
                        break;
                    case 1:
                        h27Var.d();
                        break;
                    default:
                        i27 i27Var3 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h27Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            i27Var3.d(tL_chatInviteImporter2, false);
                        }
                        i27Var3.s.e(false);
                        i27Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, kqbVar, activity, false, true);
        a8Var3.c(pqb.q7, pqb.p7);
        a8Var3.h(1.0f, i4);
        a8Var3.j(sc6.M0(2131751325, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: d27
            public final /* synthetic */ h27 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                h27 h27Var = this.b;
                switch (b32) {
                    case 0:
                        i27 i27Var2 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h27Var.r;
                        if (tL_chatInviteImporter != null) {
                            i27Var2.d(tL_chatInviteImporter, true);
                        }
                        i27Var2.s.e(false);
                        i27Var2.r = null;
                        break;
                    case 1:
                        h27Var.d();
                        break;
                    default:
                        i27 i27Var3 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h27Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            i27Var3.d(tL_chatInviteImporter2, false);
                        }
                        i27Var3.s.e(false);
                        i27Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + gl.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + gl.M(4.0f);
        }
        return this.f.getMeasuredHeight() + gl.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        i27 i27Var = this.F;
        e eVar = i27Var.g;
        if (this.r != null) {
            i27Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new cv1(bundle));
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
        kv8 kv8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / kv8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (kv8Var.getLeft() + ((int) ((kv8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (kv8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new c27(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new f27(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(t43.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : ep7.d4;
        Resources resources = getContext().getResources();
        g27 g27Var = this.E;
        int measuredWidth = (int) (g27Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (g27Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(en2.o(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ep7.J2));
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
        gl.e3(new gb6(this, (byte) 20), 80L);
    }
}

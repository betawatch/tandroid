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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class b57 extends Dialog {
    public final a57 E;
    public final /* synthetic */ c57 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final oy8 h;
    public final y47 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public af0 w;
    public BitmapDrawable x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b57(c57 c57Var, Activity activity, mc9 mc9Var, stb stbVar, boolean z) {
        super(activity, R.style.TransparentDialog2);
        this.F = c57Var;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert2).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        a57 a57Var = new a57(this, getContext());
        this.E = a57Var;
        final byte b = 1;
        setCancelable(true);
        a57Var.setVisibility(4);
        int i = xtb.G8;
        e eVar = c57Var.g;
        xtb.v0(i, eVar.getResourceProvider());
        vub.x(a57Var, mutate, i, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(a57Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, stbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        vub.h(i, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        a57Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        y47 y47Var = new y47(getContext());
        this.n = y47Var;
        oy8 oy8Var = new oy8(activity, eVar.getActionBar(), mc9Var, y47Var);
        this.h = oy8Var;
        oy8Var.setCreateThumbFromParent(true);
        a57Var.addView(oy8Var);
        y47Var.setProfileGalleryView(oy8Var);
        a57Var.addView(y47Var);
        textView.setMaxLines(1);
        vub.X(textView, xtb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(ol.o());
        a57Var.addView(textView);
        vub.X(textView2, xtb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        a57Var.addView(textView2);
        a8 a8Var = new a8(0, stbVar, activity, true, false);
        int i2 = xtb.E8;
        int i3 = xtb.F8;
        a8Var.c(i2, i3);
        int i4 = xtb.I5;
        a8Var.h(1.0f, i4);
        a8Var.j(pf6.M0(z ? 2131754371 : 2131754366, null), R.drawable.msg_requests, null);
        final byte b2 = 0;
        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: x47
            public final /* synthetic */ b57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                b57 b57Var = this.b;
                switch (b3) {
                    case 0:
                        c57 c57Var2 = b57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b57Var.r;
                        if (tL_chatInviteImporter != null) {
                            c57Var2.d(tL_chatInviteImporter, true);
                        }
                        c57Var2.s.e(false);
                        c57Var2.r = null;
                        break;
                    case 1:
                        b57Var.d();
                        break;
                    default:
                        c57 c57Var3 = b57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = b57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            c57Var3.d(tL_chatInviteImporter2, false);
                        }
                        c57Var3.s.e(false);
                        c57Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, stbVar, activity, false, false);
        a8Var2.c(i2, i3);
        a8Var2.h(1.0f, i4);
        a8Var2.j(pf6.M0(2131745316, null), R.drawable.msg_msgbubble3, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: x47
            public final /* synthetic */ b57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                b57 b57Var = this.b;
                switch (b3) {
                    case 0:
                        c57 c57Var2 = b57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b57Var.r;
                        if (tL_chatInviteImporter != null) {
                            c57Var2.d(tL_chatInviteImporter, true);
                        }
                        c57Var2.s.e(false);
                        c57Var2.r = null;
                        break;
                    case 1:
                        b57Var.d();
                        break;
                    default:
                        c57 c57Var3 = b57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = b57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            c57Var3.d(tL_chatInviteImporter2, false);
                        }
                        c57Var3.s.e(false);
                        c57Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, stbVar, activity, false, true);
        a8Var3.c(xtb.q7, xtb.p7);
        a8Var3.h(1.0f, i4);
        a8Var3.j(pf6.M0(2131751325, null), R.drawable.msg_remove, null);
        final byte b3 = 2;
        a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: x47
            public final /* synthetic */ b57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                b57 b57Var = this.b;
                switch (b32) {
                    case 0:
                        c57 c57Var2 = b57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b57Var.r;
                        if (tL_chatInviteImporter != null) {
                            c57Var2.d(tL_chatInviteImporter, true);
                        }
                        c57Var2.s.e(false);
                        c57Var2.r = null;
                        break;
                    case 1:
                        b57Var.d();
                        break;
                    default:
                        c57 c57Var3 = b57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = b57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            c57Var3.d(tL_chatInviteImporter2, false);
                        }
                        c57Var3.s.e(false);
                        c57Var3.r = null;
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + ol.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + ol.M(4.0f);
        }
        return this.f.getMeasuredHeight() + ol.M(12.0f) + measuredHeight;
    }

    public final /* synthetic */ void d() {
        c57 c57Var = this.F;
        e eVar = c57Var.g;
        if (this.r != null) {
            c57Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new bw1(bundle));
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
        oy8 oy8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / oy8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        byte b = 0;
        float f2 = 1.0f - width;
        float left = iArr[0] - (oy8Var.getLeft() + ((int) ((oy8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (oy8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new w47(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new z47(this, z, width, b));
        this.s.setDuration(220L);
        this.s.setInterpolator(j63.f);
        this.s.start();
    }

    public final void f() {
        BitmapDrawable bitmapDrawable = this.x;
        int alpha = bitmapDrawable != null ? bitmapDrawable.getAlpha() : es7.d4;
        Resources resources = getContext().getResources();
        a57 a57Var = this.E;
        int measuredWidth = (int) (a57Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (a57Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(lo2.o(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / es7.J2));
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
        ol.e3(new qc6(this, (byte) 23), 80L);
    }
}

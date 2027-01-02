// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f02 extends zu3 {
    public final /* synthetic */ byte g0;
    public boolean h0;
    public int i0;
    public int j0;
    public ValueAnimator k0;
    public final /* synthetic */ Dialog l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f02(Dialog dialog, Context context, gla glaVar, ave aveVar, byte b) {
        super(context, glaVar, null, 1, true, aveVar);
        this.g0 = b;
        this.l0 = dialog;
    }

    @Override // zu3
    public final void c() {
        byte b = this.g0;
        Dialog dialog = this.l0;
        switch (b) {
            case 0:
                ((f12) dialog).P1.invalidate();
                break;
            default:
                ((lda) dialog).P0();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.g0;
        Dialog dialog = this.l0;
        switch (b) {
            case 0:
                if (this.h0) {
                    ou3 editText = ((f12) dialog).Q1.getEditText();
                    editText.setOffsetY(editText.getOffsetY() - ((this.j0 - editText.getScrollY()) + (this.i0 - editText.getMeasuredHeight())));
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
                    ofFloat.addUpdateListener(new tl(this, editText, (byte) 8));
                    ValueAnimator valueAnimator = this.k0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    this.k0 = ofFloat;
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(q33.f);
                    ofFloat.start();
                    this.h0 = false;
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (this.h0) {
                    ou3 editText2 = ((lda) dialog).m1.getEditText();
                    editText2.setOffsetY(editText2.getOffsetY() - ((this.j0 - editText2.getScrollY()) + (this.i0 - editText2.getMeasuredHeight())));
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(editText2.getOffsetY(), 0.0f);
                    ofFloat2.addUpdateListener(new vx9(editText2, (byte) 10));
                    ValueAnimator valueAnimator2 = this.k0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    this.k0 = ofFloat2;
                    ofFloat2.setDuration(200L);
                    ofFloat2.setInterpolator(q33.f);
                    ofFloat2.start();
                    this.h0 = false;
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // zu3
    public final void f() {
        switch (this.g0) {
            case 0:
                super/*sz*/.dismiss();
                break;
        }
    }

    @Override // zu3
    public final void g() {
        byte b = this.g0;
        Dialog dialog = this.l0;
        switch (b) {
            case 0:
                super.g();
                d24 emojiView = getEmojiView();
                if (emojiView != null) {
                    emojiView.A0 = false;
                    emojiView.z2 = false;
                    emojiView.setShouldDrawBackground(false);
                    emojiView.setBottomInset(((f12) dialog).W.e);
                    break;
                }
                break;
            default:
                lda ldaVar = (lda) dialog;
                super.g();
                d24 emojiView2 = getEmojiView();
                if (emojiView2 != null) {
                    emojiView2.A0 = false;
                    emojiView2.z2 = false;
                    emojiView2.setShouldDrawBackground(false);
                    emojiView2.setBottomInset(ldaVar.A2.d);
                }
                FrameLayout frameLayout = ldaVar.W1;
                if (frameLayout != null) {
                    frameLayout.bringToFront();
                }
                sca scaVar = ldaVar.l1;
                if (scaVar != null) {
                    scaVar.bringToFront();
                }
                sca scaVar2 = ldaVar.o1;
                if (scaVar2 != null) {
                    scaVar2.bringToFront();
                    break;
                }
                break;
        }
    }

    @Override // zu3
    public final void j(ActionMode actionMode, Menu menu) {
        switch (this.g0) {
            case 0:
                e eVar = ((f12) this.l0).n1;
                if (eVar instanceof ku1) {
                    ku1.M6(menu, ((ku1) eVar).h, true, true, true, true);
                    break;
                }
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.g0) {
            case 0:
                f12 f12Var = (f12) this.l0;
                f02 f02Var = f12Var.Q1;
                if (!f12Var.D2) {
                    if (motionEvent.getX() <= f02Var.getEditText().getLeft() || motionEvent.getX() >= f02Var.getEditText().getRight() || motionEvent.getY() <= f02Var.getEditText().getTop() || motionEvent.getY() >= f02Var.getEditText().getBottom()) {
                        f12Var.A0(f02Var.getEditText(), false);
                    } else {
                        f12Var.A0(f02Var.getEditText(), true);
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.g0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((f12) this.l0).l1();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // zu3
    public final void r() {
        switch (this.g0) {
            case 0:
                ((f12) this.l0).i1();
                break;
        }
    }

    @Override // zu3
    public final void t(int i, int i2) {
        byte b = this.g0;
        boolean z = false;
        Dialog dialog = this.l0;
        switch (b) {
            case 0:
                f12 f12Var = (f12) dialog;
                c02 c02Var = f12Var.P1;
                if (TextUtils.isEmpty(getEditText().getText())) {
                    getEditText().animate().cancel();
                    getEditText().setOffsetY(0.0f);
                    this.h0 = false;
                } else {
                    this.h0 = true;
                    this.i0 = getEditText().getMeasuredHeight();
                    this.j0 = getEditText().getScrollY();
                    invalidate();
                }
                if (!f12Var.k1) {
                    if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                        z = true;
                    }
                    f12Var.Z0(z);
                }
                f12Var.d3 = c02Var.getTop() + f12Var.r3.a + f12Var.c3;
                c02Var.invalidate();
                f12Var.l1();
                break;
            default:
                lda ldaVar = (lda) dialog;
                sca scaVar = ldaVar.l1;
                if (TextUtils.isEmpty(getEditText().getText())) {
                    getEditText().animate().cancel();
                    getEditText().setOffsetY(0.0f);
                    this.h0 = false;
                } else {
                    this.h0 = true;
                    this.i0 = getEditText().getMeasuredHeight();
                    this.j0 = getEditText().getScrollY();
                    invalidate();
                }
                ldaVar.p2 = scaVar.getTop() + ldaVar.o2;
                scaVar.invalidate();
                break;
        }
    }

    @Override // zu3
    public final void x() {
        switch (this.g0) {
            case 0:
                ((f12) this.l0).t3 = true;
                break;
        }
    }
}

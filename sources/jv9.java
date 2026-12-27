// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jv9 extends View {
    public final k0a a;
    public final int b;
    public boolean c;
    public boolean d;
    public final jr7 e;
    public final /* synthetic */ mv9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv9(mv9 mv9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = mv9Var;
        this.b = i;
        int i2 = mv9Var.n;
        int d = w50.d(32.0f, an.q.x, an.M(240.0f));
        bqd bqdVar = mv9Var.r;
        e89 e89Var = new e89(this, (byte) 28);
        n1a n1aVar = new n1a(i2, d, bqdVar);
        SpannableStringBuilder l = n1aVar.l(pageButton.text, n1a.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        k0a k0aVar = new k0a(n1aVar, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, e89Var);
        this.a = k0aVar;
        this.e = new jr7(this, i, (byte) 18);
        k0aVar.e = k0aVar.h();
        setContentDescription(s2a.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a.k(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        an.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        k0a k0aVar = this.a;
        canvas.translate(0.0f, (height - k0aVar.c()) / 2.0f);
        k0aVar.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        k0a k0aVar = this.a;
        setMeasuredDimension(k0aVar.e, an.M(8.0f) + k0aVar.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mv9 mv9Var;
        kv9 kv9Var;
        jn0 jn0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        jr7 jr7Var = this.e;
        k0a k0aVar = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            k0aVar.m(true);
            an.i3(jr7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            k0aVar.m(false);
            an.r(jr7Var);
            if (z && (kv9Var = (mv9Var = this.f).I) != null && (jn0Var = mv9Var.a) != null) {
                uy9 uy9Var = ((my9) kv9Var).a;
                TL_iv.PageBlock pageBlock = jn0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        jx9 jx9Var = uy9Var.U3;
                        if (jx9Var != null) {
                            jx9Var.d();
                        }
                        TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i);
                        if (pageButton != null) {
                            TL_keyboard.RichButtonStyle richButtonStyle = pageButton.style;
                            if (richButtonStyle != null) {
                                if (richButtonStyle.bg_primary) {
                                    c = 2;
                                } else if (richButtonStyle.bg_danger) {
                                    c = 3;
                                } else if (richButtonStyle.bg_success) {
                                    c = 0;
                                }
                                if (richButtonStyle == null) {
                                    richButtonStyle = new TL_keyboard.RichButtonStyle();
                                }
                                richButtonStyle.flags = 0;
                                richButtonStyle.bg_primary = c != 1;
                                richButtonStyle.bg_danger = c != 2;
                                richButtonStyle.bg_success = c != 3;
                                richButtonStyle.link = false;
                                pageButton.style = richButtonStyle;
                            }
                            c = 1;
                            if (richButtonStyle == null) {
                            }
                            richButtonStyle.flags = 0;
                            richButtonStyle.bg_primary = c != 1;
                            richButtonStyle.bg_danger = c != 2;
                            richButtonStyle.bg_success = c != 3;
                            richButtonStyle.link = false;
                            pageButton.style = richButtonStyle;
                        }
                        uy9Var.j3.O(false);
                        jx9 jx9Var2 = uy9Var.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.h();
                        }
                        uy9Var.s3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                k0aVar.m(false);
                an.r(jr7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                k0aVar.m(false);
                an.r(jr7Var);
                return true;
            }
        }
        return true;
    }
}

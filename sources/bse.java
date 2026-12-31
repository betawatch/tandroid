// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class bse extends FrameLayout implements tue {
    public final ysa a;
    public final ase b;
    public final ase c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final wue n;

    public bse(int i, wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = wueVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        ysa ysaVar = new ysa(wueVar, context, true);
        this.a = ysaVar;
        ysaVar.setOnLinkLongPressListener(new z96(this) { // from class: zre
            public final /* synthetic */ bse b;

            {
                this.b = this;
            }

            @Override // z96
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                bse bseVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(bseVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        ysaVar.setTextSize(1, 16.0f);
        ysaVar.setGravity(rf6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(pm.M(60.0f));
        } else {
            ysaVar.setLines(1);
            ysaVar.setMaxLines(1);
            ysaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ysaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        ysaVar.setImportantForAccessibility(2);
        ysaVar.setPadding(pm.M(6.0f), pm.M(2.0f), pm.M(6.0f), pm.M(5.0f));
        float f = i - 6;
        addView(ysaVar, g2i.d(-2, -2.0f, rf6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        ase aseVar = new ase(this, context, wueVar, (byte) 0);
        this.b = aseVar;
        aseVar.setOnLinkLongPressListener(new z96(this) { // from class: zre
            public final /* synthetic */ bse b;

            {
                this.b = this;
            }

            @Override // z96
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                bse bseVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(bseVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(pm.M(60.0f));
        } else {
            aseVar.setLines(1);
            aseVar.setSingleLine(true);
        }
        aseVar.setTextSize(1, 13.0f);
        aseVar.setGravity(rf6.a0 ? 5 : 3);
        aseVar.setImportantForAccessibility(2);
        aseVar.setEllipsize(truncateAt);
        aseVar.setPadding(0, pm.M(1.0f), 0, pm.M(6.0f));
        boolean z4 = rf6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(aseVar, g2i.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(aseVar, g2i.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        ase aseVar2 = new ase(this, context, wueVar, (byte) 1);
        this.c = aseVar2;
        aseVar2.setOnLinkLongPressListener(new z96(this) { // from class: zre
            public final /* synthetic */ bse b;

            {
                this.b = this;
            }

            @Override // z96
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                bse bseVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(bseVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(pm.M(60.0f));
        } else {
            aseVar2.setLines(1);
            aseVar2.setSingleLine(true);
        }
        aseVar2.setTextSize(1, 13.0f);
        aseVar2.setGravity(rf6.a0 ? 3 : 5);
        aseVar2.setImportantForAccessibility(2);
        aseVar2.setEllipsize(truncateAt);
        aseVar2.setPadding(0, pm.M(1.0f), 0, pm.M(6.0f));
        boolean z5 = rf6.a0;
        if (z) {
            float f4 = i;
            addView(aseVar2, g2i.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(aseVar2, g2i.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, g2i.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (rf6.a0 || drawable == null) ? pm.M(23.0f) : pm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = pm.M(48.0f);
            int i = ave.c6;
            wue wueVar = this.n;
            rq9 g0 = ave.g0(M, 0, ave.u0(i, wueVar));
            xve M2 = bwe.M(i);
            imageView.setBackground(g0);
            bwe.j(imageView, g0, null, M2, wueVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = pm.M(23.0f) + (drawable != null ? pm.M(48.0f) : 0);
        boolean z = rf6.a0;
        ysa ysaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) ysaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) ysaVar.getLayoutParams()).rightMargin = M3;
        }
        ysaVar.requestLayout();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.a.setText(charSequence);
        this.b.setText(charSequence2);
        this.c.setVisibility(8);
        this.e = z;
        setWillNotDraw(!z);
    }

    public final void d(CharSequence charSequence, String str, String str2) {
        this.a.setText(charSequence);
        this.b.setText(str);
        ase aseVar = this.c;
        aseVar.setVisibility(0);
        aseVar.setText(str2);
        this.e = false;
        setWillNotDraw(true);
    }

    public ImageView getImageView() {
        return this.d;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e) {
            wue wueVar = this.n;
            Paint c = wueVar != null ? wueVar.c("paintDivider") : ave.h0;
            if (c == null) {
                c = ave.h0;
            }
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence text = this.a.getText();
        CharSequence text2 = this.b.getText();
        if (TextUtils.isEmpty(text) || TextUtils.isEmpty(text2)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) (this.f ? text2 : text));
        sb.append(": ");
        if (!this.f) {
            text = text2;
        }
        sb.append((Object) text);
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        if (!this.h) {
            i2 = View.MeasureSpec.makeMeasureSpec(pm.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        ase aseVar = this.b;
        boolean z = aseVar.b(x - aseVar.getLeft(), ((int) motionEvent.getY()) - aseVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            ysa ysaVar = this.a;
            z = ysaVar.a(x2 - ysaVar.getLeft(), ((int) motionEvent.getY()) - ysaVar.getTop()) != null;
        }
        if (z) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setContentDescriptionValueFirst(boolean z) {
        this.f = z;
    }

    public void setImage(Drawable drawable) {
        b(drawable, null);
    }

    public void setImageClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.d;
        imageView.setOnClickListener(onClickListener);
        if (onClickListener == null) {
            imageView.setClickable(false);
        }
    }

    @Override // tue
    public final void updateColors() {
        int i = ave.Rc;
        wue wueVar = this.n;
        int a = a(ave.u0(i, wueVar));
        ysa ysaVar = this.a;
        ysaVar.setLinkTextColor(a);
        ysaVar.setTextColor(ave.u0(ave.A6, wueVar));
        ysaVar.invalidate();
        int a2 = a(ave.u0(i, wueVar));
        ase aseVar = this.b;
        aseVar.setLinkTextColor(a2);
        int i2 = ave.t6;
        aseVar.setTextColor(ave.u0(i2, wueVar));
        this.c.setTextColor(ave.u0(i2, wueVar));
        aseVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public bse(wue wueVar, Context context, boolean z) {
        this(23, wueVar, context, z, false);
    }
}

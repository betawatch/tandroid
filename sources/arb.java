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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class arb extends FrameLayout implements ptb {
    public final lva a;
    public final zqb b;
    public final zqb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final stb n;

    public arb(int i, stb stbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = stbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        lva lvaVar = new lva(stbVar, context, true);
        this.a = lvaVar;
        lvaVar.setOnLinkLongPressListener(new ma6(this) { // from class: yqb
            public final /* synthetic */ arb b;

            {
                this.b = this;
            }

            @Override // ma6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                arb arbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(arbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        lvaVar.setTextSize(1, 16.0f);
        lvaVar.setGravity(pf6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(ol.M(60.0f));
        } else {
            lvaVar.setLines(1);
            lvaVar.setMaxLines(1);
            lvaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        lvaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        lvaVar.setImportantForAccessibility(2);
        lvaVar.setPadding(ol.M(6.0f), ol.M(2.0f), ol.M(6.0f), ol.M(5.0f));
        float f = i - 6;
        addView(lvaVar, tye.d(-2, -2.0f, pf6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        zqb zqbVar = new zqb(this, context, stbVar, (byte) 0);
        this.b = zqbVar;
        zqbVar.setOnLinkLongPressListener(new ma6(this) { // from class: yqb
            public final /* synthetic */ arb b;

            {
                this.b = this;
            }

            @Override // ma6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                arb arbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(arbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(ol.M(60.0f));
        } else {
            zqbVar.setLines(1);
            zqbVar.setSingleLine(true);
        }
        zqbVar.setTextSize(1, 13.0f);
        zqbVar.setGravity(pf6.a0 ? 5 : 3);
        zqbVar.setImportantForAccessibility(2);
        zqbVar.setEllipsize(truncateAt);
        zqbVar.setPadding(0, ol.M(1.0f), 0, ol.M(6.0f));
        boolean z4 = pf6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(zqbVar, tye.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(zqbVar, tye.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        zqb zqbVar2 = new zqb(this, context, stbVar, (byte) 1);
        this.c = zqbVar2;
        zqbVar2.setOnLinkLongPressListener(new ma6(this) { // from class: yqb
            public final /* synthetic */ arb b;

            {
                this.b = this;
            }

            @Override // ma6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                arb arbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(arbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(ol.M(60.0f));
        } else {
            zqbVar2.setLines(1);
            zqbVar2.setSingleLine(true);
        }
        zqbVar2.setTextSize(1, 13.0f);
        zqbVar2.setGravity(pf6.a0 ? 3 : 5);
        zqbVar2.setImportantForAccessibility(2);
        zqbVar2.setEllipsize(truncateAt);
        zqbVar2.setPadding(0, ol.M(1.0f), 0, ol.M(6.0f));
        boolean z5 = pf6.a0;
        if (z) {
            float f4 = i;
            addView(zqbVar2, tye.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(zqbVar2, tye.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tye.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (pf6.a0 || drawable == null) ? ol.M(23.0f) : ol.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = ol.M(48.0f);
            int i = xtb.i6;
            stb stbVar = this.n;
            eg0 h0 = xtb.h0(M, 0, xtb.v0(i, stbVar));
            rub M2 = vub.M(i);
            imageView.setBackground(h0);
            vub.j(imageView, h0, null, M2, stbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = ol.M(23.0f) + (drawable != null ? ol.M(48.0f) : 0);
        boolean z = pf6.a0;
        lva lvaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) lvaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) lvaVar.getLayoutParams()).rightMargin = M3;
        }
        lvaVar.requestLayout();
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
        zqb zqbVar = this.c;
        zqbVar.setVisibility(0);
        zqbVar.setText(str2);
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
            stb stbVar = this.n;
            Paint e = stbVar != null ? stbVar.e("paintDivider") : xtb.j0;
            if (e == null) {
                e = xtb.j0;
            }
            canvas.drawLine(pf6.a0 ? 0.0f : ol.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(20.0f) : 0), getMeasuredHeight() - 1, e);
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
            i2 = View.MeasureSpec.makeMeasureSpec(ol.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        zqb zqbVar = this.b;
        boolean z = zqbVar.b(x - zqbVar.getLeft(), ((int) motionEvent.getY()) - zqbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            lva lvaVar = this.a;
            z = lvaVar.a(x2 - lvaVar.getLeft(), ((int) motionEvent.getY()) - lvaVar.getTop()) != null;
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

    @Override // ptb
    public final void updateColors() {
        int i = xtb.Xc;
        stb stbVar = this.n;
        int a = a(xtb.v0(i, stbVar));
        lva lvaVar = this.a;
        lvaVar.setLinkTextColor(a);
        lvaVar.setTextColor(xtb.v0(xtb.G6, stbVar));
        lvaVar.invalidate();
        int a2 = a(xtb.v0(i, stbVar));
        zqb zqbVar = this.b;
        zqbVar.setLinkTextColor(a2);
        int i2 = xtb.z6;
        zqbVar.setTextColor(xtb.v0(i2, stbVar));
        this.c.setTextColor(xtb.v0(i2, stbVar));
        zqbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public arb(stb stbVar, Context context, boolean z) {
        this(23, stbVar, context, z, false);
    }
}

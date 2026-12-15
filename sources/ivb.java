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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class ivb extends FrameLayout implements xxb {
    public final lza a;
    public final hvb b;
    public final hvb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final ayb n;

    public ivb(int i, ayb aybVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = aybVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        lza lzaVar = new lza(aybVar, context, true);
        this.a = lzaVar;
        lzaVar.setOnLinkLongPressListener(new fd6(this) { // from class: gvb
            public final /* synthetic */ ivb b;

            {
                this.b = this;
            }

            @Override // fd6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                ivb ivbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                ivbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(ivbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                ivbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(ivbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                ivbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(ivbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        lzaVar.setTextSize(1, 16.0f);
        lzaVar.setGravity(ii6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            lzaVar.setLines(1);
            lzaVar.setMaxLines(1);
            lzaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        lzaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        lzaVar.setImportantForAccessibility(2);
        lzaVar.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(6.0f), bm.M(5.0f));
        float f = i - 6;
        addView(lzaVar, j3f.d(-2, -2.0f, ii6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        hvb hvbVar = new hvb(this, context, aybVar, (byte) 0);
        this.b = hvbVar;
        hvbVar.setOnLinkLongPressListener(new fd6(this) { // from class: gvb
            public final /* synthetic */ ivb b;

            {
                this.b = this;
            }

            @Override // fd6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                ivb ivbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                ivbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(ivbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                ivbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(ivbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                ivbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(ivbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            hvbVar.setLines(1);
            hvbVar.setSingleLine(true);
        }
        hvbVar.setTextSize(1, 13.0f);
        hvbVar.setGravity(ii6.a0 ? 5 : 3);
        hvbVar.setImportantForAccessibility(2);
        hvbVar.setEllipsize(truncateAt);
        hvbVar.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z4 = ii6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(hvbVar, j3f.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(hvbVar, j3f.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        hvb hvbVar2 = new hvb(this, context, aybVar, (byte) 1);
        this.c = hvbVar2;
        hvbVar2.setOnLinkLongPressListener(new fd6(this) { // from class: gvb
            public final /* synthetic */ ivb b;

            {
                this.b = this;
            }

            @Override // fd6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                ivb ivbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                ivbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(ivbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                ivbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(ivbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                ivbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(ivbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            hvbVar2.setLines(1);
            hvbVar2.setSingleLine(true);
        }
        hvbVar2.setTextSize(1, 13.0f);
        hvbVar2.setGravity(ii6.a0 ? 3 : 5);
        hvbVar2.setImportantForAccessibility(2);
        hvbVar2.setEllipsize(truncateAt);
        hvbVar2.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z5 = ii6.a0;
        if (z) {
            float f4 = i;
            addView(hvbVar2, j3f.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(hvbVar2, j3f.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j3f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (ii6.a0 || drawable == null) ? bm.M(23.0f) : bm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = bm.M(48.0f);
            int i = eyb.c6;
            ayb aybVar = this.n;
            xv9 f0 = eyb.f0(M, 0, eyb.u0(i, aybVar));
            czb M2 = gzb.M(i);
            imageView.setBackground(f0);
            gzb.j(imageView, f0, null, M2, aybVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = bm.M(23.0f) + (drawable != null ? bm.M(48.0f) : 0);
        boolean z = ii6.a0;
        lza lzaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) lzaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) lzaVar.getLayoutParams()).rightMargin = M3;
        }
        lzaVar.requestLayout();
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
        hvb hvbVar = this.c;
        hvbVar.setVisibility(0);
        hvbVar.setText(str2);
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
            ayb aybVar = this.n;
            Paint c = aybVar != null ? aybVar.c("paintDivider") : eyb.h0;
            if (c == null) {
                c = eyb.h0;
            }
            canvas.drawLine(ii6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ii6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
            i2 = View.MeasureSpec.makeMeasureSpec(bm.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        hvb hvbVar = this.b;
        boolean z = hvbVar.b(x - hvbVar.getLeft(), ((int) motionEvent.getY()) - hvbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            lza lzaVar = this.a;
            z = lzaVar.a(x2 - lzaVar.getLeft(), ((int) motionEvent.getY()) - lzaVar.getTop()) != null;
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

    @Override // xxb
    public final void updateColors() {
        int i = eyb.Rc;
        ayb aybVar = this.n;
        int a = a(eyb.u0(i, aybVar));
        lza lzaVar = this.a;
        lzaVar.setLinkTextColor(a);
        lzaVar.setTextColor(eyb.u0(eyb.A6, aybVar));
        lzaVar.invalidate();
        int a2 = a(eyb.u0(i, aybVar));
        hvb hvbVar = this.b;
        hvbVar.setLinkTextColor(a2);
        int i2 = eyb.t6;
        hvbVar.setTextColor(eyb.u0(i2, aybVar));
        this.c.setTextColor(eyb.u0(i2, aybVar));
        hvbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public ivb(ayb aybVar, Context context, boolean z) {
        this(23, aybVar, context, z, false);
    }
}

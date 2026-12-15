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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class gvb extends FrameLayout implements vxb {
    public final kza a;
    public final fvb b;
    public final fvb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final yxb n;

    public gvb(int i, yxb yxbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = yxbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        kza kzaVar = new kza(yxbVar, context, true);
        this.a = kzaVar;
        kzaVar.setOnLinkLongPressListener(new ed6(this) { // from class: evb
            public final /* synthetic */ gvb b;

            {
                this.b = this;
            }

            @Override // ed6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                gvb gvbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(gvbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(gvbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(gvbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        kzaVar.setTextSize(1, 16.0f);
        kzaVar.setGravity(hi6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            kzaVar.setLines(1);
            kzaVar.setMaxLines(1);
            kzaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        kzaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        kzaVar.setImportantForAccessibility(2);
        kzaVar.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(6.0f), bm.M(5.0f));
        float f = i - 6;
        addView(kzaVar, h3f.d(-2, -2.0f, hi6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        fvb fvbVar = new fvb(this, context, yxbVar, (byte) 0);
        this.b = fvbVar;
        fvbVar.setOnLinkLongPressListener(new ed6(this) { // from class: evb
            public final /* synthetic */ gvb b;

            {
                this.b = this;
            }

            @Override // ed6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                gvb gvbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(gvbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(gvbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(gvbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            fvbVar.setLines(1);
            fvbVar.setSingleLine(true);
        }
        fvbVar.setTextSize(1, 13.0f);
        fvbVar.setGravity(hi6.a0 ? 5 : 3);
        fvbVar.setImportantForAccessibility(2);
        fvbVar.setEllipsize(truncateAt);
        fvbVar.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z4 = hi6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(fvbVar, h3f.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(fvbVar, h3f.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        fvb fvbVar2 = new fvb(this, context, yxbVar, (byte) 1);
        this.c = fvbVar2;
        fvbVar2.setOnLinkLongPressListener(new ed6(this) { // from class: evb
            public final /* synthetic */ gvb b;

            {
                this.b = this;
            }

            @Override // ed6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                gvb gvbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(gvbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(gvbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(gvbVar.b);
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
            fvbVar2.setLines(1);
            fvbVar2.setSingleLine(true);
        }
        fvbVar2.setTextSize(1, 13.0f);
        fvbVar2.setGravity(hi6.a0 ? 3 : 5);
        fvbVar2.setImportantForAccessibility(2);
        fvbVar2.setEllipsize(truncateAt);
        fvbVar2.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z5 = hi6.a0;
        if (z) {
            float f4 = i;
            addView(fvbVar2, h3f.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(fvbVar2, h3f.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, h3f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (hi6.a0 || drawable == null) ? bm.M(23.0f) : bm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = bm.M(48.0f);
            int i = cyb.c6;
            yxb yxbVar = this.n;
            wv9 f0 = cyb.f0(M, 0, cyb.u0(i, yxbVar));
            azb M2 = ezb.M(i);
            imageView.setBackground(f0);
            ezb.j(imageView, f0, null, M2, yxbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = bm.M(23.0f) + (drawable != null ? bm.M(48.0f) : 0);
        boolean z = hi6.a0;
        kza kzaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) kzaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) kzaVar.getLayoutParams()).rightMargin = M3;
        }
        kzaVar.requestLayout();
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
        fvb fvbVar = this.c;
        fvbVar.setVisibility(0);
        fvbVar.setText(str2);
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
            yxb yxbVar = this.n;
            Paint c = yxbVar != null ? yxbVar.c("paintDivider") : cyb.h0;
            if (c == null) {
                c = cyb.h0;
            }
            canvas.drawLine(hi6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
        fvb fvbVar = this.b;
        boolean z = fvbVar.b(x - fvbVar.getLeft(), ((int) motionEvent.getY()) - fvbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            kza kzaVar = this.a;
            z = kzaVar.a(x2 - kzaVar.getLeft(), ((int) motionEvent.getY()) - kzaVar.getTop()) != null;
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

    @Override // vxb
    public final void updateColors() {
        int i = cyb.Rc;
        yxb yxbVar = this.n;
        int a = a(cyb.u0(i, yxbVar));
        kza kzaVar = this.a;
        kzaVar.setLinkTextColor(a);
        kzaVar.setTextColor(cyb.u0(cyb.A6, yxbVar));
        kzaVar.invalidate();
        int a2 = a(cyb.u0(i, yxbVar));
        fvb fvbVar = this.b;
        fvbVar.setLinkTextColor(a2);
        int i2 = cyb.t6;
        fvbVar.setTextColor(cyb.u0(i2, yxbVar));
        this.c.setTextColor(cyb.u0(i2, yxbVar));
        fvbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public gvb(yxb yxbVar, Context context, boolean z) {
        this(23, yxbVar, context, z, false);
    }
}

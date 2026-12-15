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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class kvb extends FrameLayout implements zxb {
    public final nza a;
    public final jvb b;
    public final jvb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final cyb n;

    public kvb(int i, cyb cybVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = cybVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        nza nzaVar = new nza(cybVar, context, true);
        this.a = nzaVar;
        nzaVar.setOnLinkLongPressListener(new hd6(this) { // from class: ivb
            public final /* synthetic */ kvb b;

            {
                this.b = this;
            }

            @Override // hd6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                kvb kvbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                kvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(kvbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                kvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(kvbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                kvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(kvbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        nzaVar.setTextSize(1, 16.0f);
        nzaVar.setGravity(ki6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            nzaVar.setLines(1);
            nzaVar.setMaxLines(1);
            nzaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        nzaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        nzaVar.setImportantForAccessibility(2);
        nzaVar.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(6.0f), bm.M(5.0f));
        float f = i - 6;
        addView(nzaVar, l3f.d(-2, -2.0f, ki6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        jvb jvbVar = new jvb(this, context, cybVar, (byte) 0);
        this.b = jvbVar;
        jvbVar.setOnLinkLongPressListener(new hd6(this) { // from class: ivb
            public final /* synthetic */ kvb b;

            {
                this.b = this;
            }

            @Override // hd6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                kvb kvbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                kvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(kvbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                kvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(kvbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                kvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(kvbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            jvbVar.setLines(1);
            jvbVar.setSingleLine(true);
        }
        jvbVar.setTextSize(1, 13.0f);
        jvbVar.setGravity(ki6.a0 ? 5 : 3);
        jvbVar.setImportantForAccessibility(2);
        jvbVar.setEllipsize(truncateAt);
        jvbVar.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z4 = ki6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(jvbVar, l3f.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(jvbVar, l3f.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        jvb jvbVar2 = new jvb(this, context, cybVar, (byte) 1);
        this.c = jvbVar2;
        jvbVar2.setOnLinkLongPressListener(new hd6(this) { // from class: ivb
            public final /* synthetic */ kvb b;

            {
                this.b = this;
            }

            @Override // hd6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                kvb kvbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                kvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(kvbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                kvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(kvbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                kvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(kvbVar.b);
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
            jvbVar2.setLines(1);
            jvbVar2.setSingleLine(true);
        }
        jvbVar2.setTextSize(1, 13.0f);
        jvbVar2.setGravity(ki6.a0 ? 3 : 5);
        jvbVar2.setImportantForAccessibility(2);
        jvbVar2.setEllipsize(truncateAt);
        jvbVar2.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z5 = ki6.a0;
        if (z) {
            float f4 = i;
            addView(jvbVar2, l3f.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(jvbVar2, l3f.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, l3f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (ki6.a0 || drawable == null) ? bm.M(23.0f) : bm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = bm.M(48.0f);
            int i = gyb.c6;
            cyb cybVar = this.n;
            zv9 f0 = gyb.f0(M, 0, gyb.u0(i, cybVar));
            ezb M2 = izb.M(i);
            imageView.setBackground(f0);
            izb.j(imageView, f0, null, M2, cybVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = bm.M(23.0f) + (drawable != null ? bm.M(48.0f) : 0);
        boolean z = ki6.a0;
        nza nzaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) nzaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) nzaVar.getLayoutParams()).rightMargin = M3;
        }
        nzaVar.requestLayout();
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
        jvb jvbVar = this.c;
        jvbVar.setVisibility(0);
        jvbVar.setText(str2);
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
            cyb cybVar = this.n;
            Paint c = cybVar != null ? cybVar.c("paintDivider") : gyb.h0;
            if (c == null) {
                c = gyb.h0;
            }
            canvas.drawLine(ki6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
        jvb jvbVar = this.b;
        boolean z = jvbVar.b(x - jvbVar.getLeft(), ((int) motionEvent.getY()) - jvbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            nza nzaVar = this.a;
            z = nzaVar.a(x2 - nzaVar.getLeft(), ((int) motionEvent.getY()) - nzaVar.getTop()) != null;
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

    @Override // zxb
    public final void updateColors() {
        int i = gyb.Rc;
        cyb cybVar = this.n;
        int a = a(gyb.u0(i, cybVar));
        nza nzaVar = this.a;
        nzaVar.setLinkTextColor(a);
        nzaVar.setTextColor(gyb.u0(gyb.A6, cybVar));
        nzaVar.invalidate();
        int a2 = a(gyb.u0(i, cybVar));
        jvb jvbVar = this.b;
        jvbVar.setLinkTextColor(a2);
        int i2 = gyb.t6;
        jvbVar.setTextColor(gyb.u0(i2, cybVar));
        this.c.setTextColor(gyb.u0(i2, cybVar));
        jvbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public kvb(cyb cybVar, Context context, boolean z) {
        this(23, cybVar, context, z, false);
    }
}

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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class hqb extends FrameLayout implements xsb {
    public final sua a;
    public final gqb b;
    public final gqb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final atb n;

    public hqb(int i, atb atbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = atbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        sua suaVar = new sua(atbVar, context, true);
        this.a = suaVar;
        suaVar.setOnLinkLongPressListener(new s96(this) { // from class: fqb
            public final /* synthetic */ hqb b;

            {
                this.b = this;
            }

            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                hqb hqbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(hqbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        suaVar.setTextSize(1, 16.0f);
        suaVar.setGravity(ue6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            suaVar.setLines(1);
            suaVar.setMaxLines(1);
            suaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        suaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        suaVar.setImportantForAccessibility(2);
        suaVar.setPadding(gl.M(6.0f), gl.M(2.0f), gl.M(6.0f), gl.M(5.0f));
        float f = i - 6;
        addView(suaVar, vxe.d(-2, -2.0f, ue6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        gqb gqbVar = new gqb(this, context, atbVar, (byte) 0);
        this.b = gqbVar;
        gqbVar.setOnLinkLongPressListener(new s96(this) { // from class: fqb
            public final /* synthetic */ hqb b;

            {
                this.b = this;
            }

            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                hqb hqbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(hqbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            gqbVar.setLines(1);
            gqbVar.setSingleLine(true);
        }
        gqbVar.setTextSize(1, 13.0f);
        gqbVar.setGravity(ue6.a0 ? 5 : 3);
        gqbVar.setImportantForAccessibility(2);
        gqbVar.setEllipsize(truncateAt);
        gqbVar.setPadding(0, gl.M(1.0f), 0, gl.M(6.0f));
        boolean z4 = ue6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(gqbVar, vxe.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(gqbVar, vxe.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        gqb gqbVar2 = new gqb(this, context, atbVar, (byte) 1);
        this.c = gqbVar2;
        gqbVar2.setOnLinkLongPressListener(new s96(this) { // from class: fqb
            public final /* synthetic */ hqb b;

            {
                this.b = this;
            }

            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                hqb hqbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(hqbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            gqbVar2.setLines(1);
            gqbVar2.setSingleLine(true);
        }
        gqbVar2.setTextSize(1, 13.0f);
        gqbVar2.setGravity(ue6.a0 ? 3 : 5);
        gqbVar2.setImportantForAccessibility(2);
        gqbVar2.setEllipsize(truncateAt);
        gqbVar2.setPadding(0, gl.M(1.0f), 0, gl.M(6.0f));
        boolean z5 = ue6.a0;
        if (z) {
            float f4 = i;
            addView(gqbVar2, vxe.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(gqbVar2, vxe.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, vxe.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (ue6.a0 || drawable == null) ? gl.M(23.0f) : gl.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = gl.M(48.0f);
            int i = etb.i6;
            atb atbVar = this.n;
            rf0 h0 = etb.h0(M, 0, etb.v0(i, atbVar));
            ytb M2 = cub.M(i);
            imageView.setBackground(h0);
            cub.j(imageView, h0, null, M2, atbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = gl.M(23.0f) + (drawable != null ? gl.M(48.0f) : 0);
        boolean z = ue6.a0;
        sua suaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) suaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) suaVar.getLayoutParams()).rightMargin = M3;
        }
        suaVar.requestLayout();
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
        gqb gqbVar = this.c;
        gqbVar.setVisibility(0);
        gqbVar.setText(str2);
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
            atb atbVar = this.n;
            Paint e = atbVar != null ? atbVar.e("paintDivider") : etb.j0;
            if (e == null) {
                e = etb.j0;
            }
            canvas.drawLine(ue6.a0 ? 0.0f : gl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(20.0f) : 0), getMeasuredHeight() - 1, e);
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
            i2 = View.MeasureSpec.makeMeasureSpec(gl.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        gqb gqbVar = this.b;
        boolean z = gqbVar.b(x - gqbVar.getLeft(), ((int) motionEvent.getY()) - gqbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            sua suaVar = this.a;
            z = suaVar.a(x2 - suaVar.getLeft(), ((int) motionEvent.getY()) - suaVar.getTop()) != null;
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

    @Override // xsb
    public final void updateColors() {
        int i = etb.Xc;
        atb atbVar = this.n;
        int a = a(etb.v0(i, atbVar));
        sua suaVar = this.a;
        suaVar.setLinkTextColor(a);
        suaVar.setTextColor(etb.v0(etb.G6, atbVar));
        suaVar.invalidate();
        int a2 = a(etb.v0(i, atbVar));
        gqb gqbVar = this.b;
        gqbVar.setLinkTextColor(a2);
        int i2 = etb.z6;
        gqbVar.setTextColor(etb.v0(i2, atbVar));
        this.c.setTextColor(etb.v0(i2, atbVar));
        gqbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public hqb(atb atbVar, Context context, boolean z) {
        this(23, atbVar, context, z, false);
    }
}

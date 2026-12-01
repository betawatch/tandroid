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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class fqb extends FrameLayout implements vsb {
    public final rua a;
    public final eqb b;
    public final eqb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final ysb n;

    public fqb(int i, ysb ysbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = ysbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        rua ruaVar = new rua(ysbVar, context, true);
        this.a = ruaVar;
        ruaVar.setOnLinkLongPressListener(new s96(this) { // from class: dqb
            public final /* synthetic */ fqb b;

            {
                this.b = this;
            }

            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                fqb fqbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(fqbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        ruaVar.setTextSize(1, 16.0f);
        ruaVar.setGravity(ve6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            ruaVar.setLines(1);
            ruaVar.setMaxLines(1);
            ruaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ruaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        ruaVar.setImportantForAccessibility(2);
        ruaVar.setPadding(gl.M(6.0f), gl.M(2.0f), gl.M(6.0f), gl.M(5.0f));
        float f = i - 6;
        addView(ruaVar, uxe.d(-2, -2.0f, ve6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        eqb eqbVar = new eqb(this, context, ysbVar, (byte) 0);
        this.b = eqbVar;
        eqbVar.setOnLinkLongPressListener(new s96(this) { // from class: dqb
            public final /* synthetic */ fqb b;

            {
                this.b = this;
            }

            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                fqb fqbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(fqbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            eqbVar.setLines(1);
            eqbVar.setSingleLine(true);
        }
        eqbVar.setTextSize(1, 13.0f);
        eqbVar.setGravity(ve6.a0 ? 5 : 3);
        eqbVar.setImportantForAccessibility(2);
        eqbVar.setEllipsize(truncateAt);
        eqbVar.setPadding(0, gl.M(1.0f), 0, gl.M(6.0f));
        boolean z4 = ve6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(eqbVar, uxe.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(eqbVar, uxe.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        eqb eqbVar2 = new eqb(this, context, ysbVar, (byte) 1);
        this.c = eqbVar2;
        eqbVar2.setOnLinkLongPressListener(new s96(this) { // from class: dqb
            public final /* synthetic */ fqb b;

            {
                this.b = this;
            }

            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                fqb fqbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(fqbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(fqbVar.b);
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
            eqbVar2.setLines(1);
            eqbVar2.setSingleLine(true);
        }
        eqbVar2.setTextSize(1, 13.0f);
        eqbVar2.setGravity(ve6.a0 ? 3 : 5);
        eqbVar2.setImportantForAccessibility(2);
        eqbVar2.setEllipsize(truncateAt);
        eqbVar2.setPadding(0, gl.M(1.0f), 0, gl.M(6.0f));
        boolean z5 = ve6.a0;
        if (z) {
            float f4 = i;
            addView(eqbVar2, uxe.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(eqbVar2, uxe.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, uxe.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (ve6.a0 || drawable == null) ? gl.M(23.0f) : gl.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = gl.M(48.0f);
            int i = ctb.i6;
            ysb ysbVar = this.n;
            rf0 h0 = ctb.h0(M, 0, ctb.v0(i, ysbVar));
            wtb M2 = aub.M(i);
            imageView.setBackground(h0);
            aub.j(imageView, h0, null, M2, ysbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = gl.M(23.0f) + (drawable != null ? gl.M(48.0f) : 0);
        boolean z = ve6.a0;
        rua ruaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) ruaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) ruaVar.getLayoutParams()).rightMargin = M3;
        }
        ruaVar.requestLayout();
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
        eqb eqbVar = this.c;
        eqbVar.setVisibility(0);
        eqbVar.setText(str2);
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
            ysb ysbVar = this.n;
            Paint e = ysbVar != null ? ysbVar.e("paintDivider") : ctb.j0;
            if (e == null) {
                e = ctb.j0;
            }
            canvas.drawLine(ve6.a0 ? 0.0f : gl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(20.0f) : 0), getMeasuredHeight() - 1, e);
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
        eqb eqbVar = this.b;
        boolean z = eqbVar.b(x - eqbVar.getLeft(), ((int) motionEvent.getY()) - eqbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            rua ruaVar = this.a;
            z = ruaVar.a(x2 - ruaVar.getLeft(), ((int) motionEvent.getY()) - ruaVar.getTop()) != null;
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

    @Override // vsb
    public final void updateColors() {
        int i = ctb.Xc;
        ysb ysbVar = this.n;
        int a = a(ctb.v0(i, ysbVar));
        rua ruaVar = this.a;
        ruaVar.setLinkTextColor(a);
        ruaVar.setTextColor(ctb.v0(ctb.G6, ysbVar));
        ruaVar.invalidate();
        int a2 = a(ctb.v0(i, ysbVar));
        eqb eqbVar = this.b;
        eqbVar.setLinkTextColor(a2);
        int i2 = ctb.z6;
        eqbVar.setTextColor(ctb.v0(i2, ysbVar));
        this.c.setTextColor(ctb.v0(i2, ysbVar));
        eqbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public fqb(ysb ysbVar, Context context, boolean z) {
        this(23, ysbVar, context, z, false);
    }
}

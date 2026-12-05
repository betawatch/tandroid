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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class nsb extends FrameLayout implements evb {
    public final ywa a;
    public final msb b;
    public final msb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final hvb n;

    public nsb(int i, hvb hvbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = hvbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        ywa ywaVar = new ywa(hvbVar, context, true);
        this.a = ywaVar;
        ywaVar.setOnLinkLongPressListener(new xa6(this) { // from class: lsb
            public final /* synthetic */ nsb b;

            {
                this.b = this;
            }

            @Override // xa6
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                nsb nsbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(nsbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        ywaVar.setTextSize(1, 16.0f);
        ywaVar.setGravity(ag6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(pl.M(60.0f));
        } else {
            ywaVar.setLines(1);
            ywaVar.setMaxLines(1);
            ywaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ywaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        ywaVar.setImportantForAccessibility(2);
        ywaVar.setPadding(pl.M(6.0f), pl.M(2.0f), pl.M(6.0f), pl.M(5.0f));
        float f = i - 6;
        addView(ywaVar, j0f.d(-2, -2.0f, ag6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        msb msbVar = new msb(this, context, hvbVar, (byte) 0);
        this.b = msbVar;
        msbVar.setOnLinkLongPressListener(new xa6(this) { // from class: lsb
            public final /* synthetic */ nsb b;

            {
                this.b = this;
            }

            @Override // xa6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                nsb nsbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(nsbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(pl.M(60.0f));
        } else {
            msbVar.setLines(1);
            msbVar.setSingleLine(true);
        }
        msbVar.setTextSize(1, 13.0f);
        msbVar.setGravity(ag6.a0 ? 5 : 3);
        msbVar.setImportantForAccessibility(2);
        msbVar.setEllipsize(truncateAt);
        msbVar.setPadding(0, pl.M(1.0f), 0, pl.M(6.0f));
        boolean z4 = ag6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(msbVar, j0f.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(msbVar, j0f.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        msb msbVar2 = new msb(this, context, hvbVar, (byte) 1);
        this.c = msbVar2;
        msbVar2.setOnLinkLongPressListener(new xa6(this) { // from class: lsb
            public final /* synthetic */ nsb b;

            {
                this.b = this;
            }

            @Override // xa6
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                nsb nsbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(nsbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(pl.M(60.0f));
        } else {
            msbVar2.setLines(1);
            msbVar2.setSingleLine(true);
        }
        msbVar2.setTextSize(1, 13.0f);
        msbVar2.setGravity(ag6.a0 ? 3 : 5);
        msbVar2.setImportantForAccessibility(2);
        msbVar2.setEllipsize(truncateAt);
        msbVar2.setPadding(0, pl.M(1.0f), 0, pl.M(6.0f));
        boolean z5 = ag6.a0;
        if (z) {
            float f4 = i;
            addView(msbVar2, j0f.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(msbVar2, j0f.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j0f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (ag6.a0 || drawable == null) ? pl.M(23.0f) : pl.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = pl.M(48.0f);
            int i = lvb.i6;
            hvb hvbVar = this.n;
            fg0 h0 = lvb.h0(M, 0, lvb.v0(i, hvbVar));
            fwb M2 = jwb.M(i);
            imageView.setBackground(h0);
            jwb.j(imageView, h0, null, M2, hvbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = pl.M(23.0f) + (drawable != null ? pl.M(48.0f) : 0);
        boolean z = ag6.a0;
        ywa ywaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) ywaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) ywaVar.getLayoutParams()).rightMargin = M3;
        }
        ywaVar.requestLayout();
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
        msb msbVar = this.c;
        msbVar.setVisibility(0);
        msbVar.setText(str2);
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
            hvb hvbVar = this.n;
            Paint e = hvbVar != null ? hvbVar.e("paintDivider") : lvb.j0;
            if (e == null) {
                e = lvb.j0;
            }
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(20.0f) : 0), getMeasuredHeight() - 1, e);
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
            i2 = View.MeasureSpec.makeMeasureSpec(pl.M(60.0f) + (this.e ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        msb msbVar = this.b;
        boolean z = msbVar.b(x - msbVar.getLeft(), ((int) motionEvent.getY()) - msbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            ywa ywaVar = this.a;
            z = ywaVar.a(x2 - ywaVar.getLeft(), ((int) motionEvent.getY()) - ywaVar.getTop()) != null;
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

    @Override // evb
    public final void updateColors() {
        int i = lvb.Xc;
        hvb hvbVar = this.n;
        int a = a(lvb.v0(i, hvbVar));
        ywa ywaVar = this.a;
        ywaVar.setLinkTextColor(a);
        ywaVar.setTextColor(lvb.v0(lvb.G6, hvbVar));
        ywaVar.invalidate();
        int a2 = a(lvb.v0(i, hvbVar));
        msb msbVar = this.b;
        msbVar.setLinkTextColor(a2);
        int i2 = lvb.z6;
        msbVar.setTextColor(lvb.v0(i2, hvbVar));
        this.c.setTextColor(lvb.v0(i2, hvbVar));
        msbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    public nsb(hvb hvbVar, Context context, boolean z) {
        this(23, hvbVar, context, z, false);
    }
}

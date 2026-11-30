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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class rnb extends FrameLayout implements hqb {
    public final fsa a;
    public final qnb b;
    public final qnb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final kqb n;

    public rnb(int i, kqb kqbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = kqbVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        fsa fsaVar = new fsa(kqbVar, context, true);
        this.a = fsaVar;
        fsaVar.setOnLinkLongPressListener(new r76(this) { // from class: pnb
            public final /* synthetic */ rnb b;

            {
                this.b = this;
            }

            @Override // r76
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                rnb rnbVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                rnbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(rnbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                rnbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(rnbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                rnbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(rnbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        fsaVar.setTextSize(1, 16.0f);
        fsaVar.setGravity(sc6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            fsaVar.setLines(1);
            fsaVar.setMaxLines(1);
            fsaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fsaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        fsaVar.setImportantForAccessibility(2);
        fsaVar.setPadding(gl.M(6.0f), gl.M(2.0f), gl.M(6.0f), gl.M(5.0f));
        float f = i - 6;
        addView(fsaVar, que.d(-2, -2.0f, sc6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        qnb qnbVar = new qnb(this, context, kqbVar, (byte) 0);
        this.b = qnbVar;
        qnbVar.setOnLinkLongPressListener(new r76(this) { // from class: pnb
            public final /* synthetic */ rnb b;

            {
                this.b = this;
            }

            @Override // r76
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                rnb rnbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                rnbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(rnbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                rnbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(rnbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                rnbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(rnbVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            qnbVar.setLines(1);
            qnbVar.setSingleLine(true);
        }
        qnbVar.setTextSize(1, 13.0f);
        qnbVar.setGravity(sc6.a0 ? 5 : 3);
        qnbVar.setImportantForAccessibility(2);
        qnbVar.setEllipsize(truncateAt);
        qnbVar.setPadding(0, gl.M(1.0f), 0, gl.M(6.0f));
        boolean z4 = sc6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(qnbVar, que.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(qnbVar, que.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        qnb qnbVar2 = new qnb(this, context, kqbVar, (byte) 1);
        this.c = qnbVar2;
        qnbVar2.setOnLinkLongPressListener(new r76(this) { // from class: pnb
            public final /* synthetic */ rnb b;

            {
                this.b = this;
            }

            @Override // r76
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                rnb rnbVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                rnbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(rnbVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                rnbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(rnbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                rnbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(rnbVar.b);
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
            qnbVar2.setLines(1);
            qnbVar2.setSingleLine(true);
        }
        qnbVar2.setTextSize(1, 13.0f);
        qnbVar2.setGravity(sc6.a0 ? 3 : 5);
        qnbVar2.setImportantForAccessibility(2);
        qnbVar2.setEllipsize(truncateAt);
        qnbVar2.setPadding(0, gl.M(1.0f), 0, gl.M(6.0f));
        boolean z5 = sc6.a0;
        if (z) {
            float f4 = i;
            addView(qnbVar2, que.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(qnbVar2, que.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, que.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (sc6.a0 || drawable == null) ? gl.M(23.0f) : gl.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = gl.M(48.0f);
            int i = pqb.i6;
            kqb kqbVar = this.n;
            hf0 h0 = pqb.h0(M, 0, pqb.v0(i, kqbVar));
            jrb M2 = nrb.M(i);
            imageView.setBackground(h0);
            nrb.j(imageView, h0, null, M2, kqbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = gl.M(23.0f) + (drawable != null ? gl.M(48.0f) : 0);
        boolean z = sc6.a0;
        fsa fsaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) fsaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) fsaVar.getLayoutParams()).rightMargin = M3;
        }
        fsaVar.requestLayout();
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
        qnb qnbVar = this.c;
        qnbVar.setVisibility(0);
        qnbVar.setText(str2);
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
            kqb kqbVar = this.n;
            Paint d = kqbVar != null ? kqbVar.d("paintDivider") : pqb.j0;
            if (d == null) {
                d = pqb.j0;
            }
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(20.0f) : 0), getMeasuredHeight() - 1, d);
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
        qnb qnbVar = this.b;
        boolean z = qnbVar.b(x - qnbVar.getLeft(), ((int) motionEvent.getY()) - qnbVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            fsa fsaVar = this.a;
            z = fsaVar.a(x2 - fsaVar.getLeft(), ((int) motionEvent.getY()) - fsaVar.getTop()) != null;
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

    @Override // hqb
    public final void updateColors() {
        int i = pqb.Xc;
        kqb kqbVar = this.n;
        int a = a(pqb.v0(i, kqbVar));
        fsa fsaVar = this.a;
        fsaVar.setLinkTextColor(a);
        fsaVar.setTextColor(pqb.v0(pqb.G6, kqbVar));
        fsaVar.invalidate();
        int a2 = a(pqb.v0(i, kqbVar));
        qnb qnbVar = this.b;
        qnbVar.setLinkTextColor(a2);
        int i2 = pqb.z6;
        qnbVar.setTextColor(pqb.v0(i2, kqbVar));
        this.c.setTextColor(pqb.v0(i2, kqbVar));
        qnbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public rnb(kqb kqbVar, Context context, boolean z) {
        this(23, kqbVar, context, z, false);
    }
}

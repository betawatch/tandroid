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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class gse extends FrameLayout implements xue {
    public final coa a;
    public final fse b;
    public final fse c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final ave n;

    public gse(int i, ave aveVar, Context context, boolean z, boolean z2) {
        super(context);
        this.n = aveVar;
        final byte b = 0;
        final byte b2 = 1;
        boolean z3 = z || z2;
        this.h = z3;
        coa coaVar = new coa(aveVar, context, true);
        this.a = coaVar;
        coaVar.setOnLinkLongPressListener(new w76(this) { // from class: ese
            public final /* synthetic */ gse b;

            {
                this.b = this;
            }

            @Override // w76
            public final void a(ClickableSpan clickableSpan) {
                byte b3 = b;
                gse gseVar = this.b;
                switch (b3) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                gseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(gseVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                gseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(gseVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                gseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(gseVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        coaVar.setTextSize(1, 16.0f);
        coaVar.setGravity(md6.a0 ? 5 : 3);
        if (z) {
            setMinimumHeight(pm.M(60.0f));
        } else {
            coaVar.setLines(1);
            coaVar.setMaxLines(1);
            coaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        coaVar.setEllipsize(truncateAt);
        final byte b3 = 2;
        coaVar.setImportantForAccessibility(2);
        coaVar.setPadding(pm.M(6.0f), pm.M(2.0f), pm.M(6.0f), pm.M(5.0f));
        float f = i - 6;
        addView(coaVar, f2i.d(-2, -2.0f, md6.a0 ? 5 : 3, f, 6.0f, f, z ? 27.0f : 0.0f));
        fse fseVar = new fse(this, context, aveVar, (byte) 0);
        this.b = fseVar;
        fseVar.setOnLinkLongPressListener(new w76(this) { // from class: ese
            public final /* synthetic */ gse b;

            {
                this.b = this;
            }

            @Override // w76
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b2;
                gse gseVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                gseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(gseVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                gseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(gseVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                gseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(gseVar.b);
                            break;
                        }
                        break;
                }
            }
        });
        if (z2) {
            setMinimumHeight(pm.M(60.0f));
        } else {
            fseVar.setLines(1);
            fseVar.setSingleLine(true);
        }
        fseVar.setTextSize(1, 13.0f);
        fseVar.setGravity(md6.a0 ? 5 : 3);
        fseVar.setImportantForAccessibility(2);
        fseVar.setEllipsize(truncateAt);
        fseVar.setPadding(0, pm.M(1.0f), 0, pm.M(6.0f));
        boolean z4 = md6.a0;
        if (z) {
            int i2 = (z4 ? 5 : 3) | 80;
            float f2 = i;
            addView(fseVar, f2i.d(-1, -2.0f, i2, f2, 32.0f, f2, 4.0f));
        } else {
            int i3 = z4 ? 5 : 3;
            float f3 = i;
            addView(fseVar, f2i.d(-1, -2.0f, i3, f3, 32.0f, f3, 4.0f));
        }
        fse fseVar2 = new fse(this, context, aveVar, (byte) 1);
        this.c = fseVar2;
        fseVar2.setOnLinkLongPressListener(new w76(this) { // from class: ese
            public final /* synthetic */ gse b;

            {
                this.b = this;
            }

            @Override // w76
            public final void a(ClickableSpan clickableSpan) {
                byte b32 = b3;
                gse gseVar = this.b;
                switch (b32) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                gseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(gseVar.a);
                            break;
                        }
                        break;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                gseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(gseVar.b);
                            break;
                        }
                        break;
                    default:
                        if (clickableSpan != null) {
                            try {
                                gseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(gseVar.b);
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
            fseVar2.setLines(1);
            fseVar2.setSingleLine(true);
        }
        fseVar2.setTextSize(1, 13.0f);
        fseVar2.setGravity(md6.a0 ? 3 : 5);
        fseVar2.setImportantForAccessibility(2);
        fseVar2.setEllipsize(truncateAt);
        fseVar2.setPadding(0, pm.M(1.0f), 0, pm.M(6.0f));
        boolean z5 = md6.a0;
        if (z) {
            float f4 = i;
            addView(fseVar2, f2i.d(-1, -2.0f, (z5 ? 5 : 3) | 80, f4, 32.0f, f4, 4.0f));
        } else {
            float f5 = i;
            addView(fseVar2, f2i.d(-1, -2.0f, z5 ? 5 : 3, f5, 32.0f, f5, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, f2i.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = (md6.a0 || drawable == null) ? pm.M(23.0f) : pm.M(58.0f);
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        imageView.setFocusable(drawable != null);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M = pm.M(48.0f);
            int i = eve.c6;
            ave aveVar = this.n;
            km9 g0 = eve.g0(M, 0, eve.u0(i, aveVar));
            bwe M2 = fwe.M(i);
            imageView.setBackground(g0);
            fwe.j(imageView, g0, null, M2, aveVar);
            imageView.setImportantForAccessibility(1);
        }
        int M3 = pm.M(23.0f) + (drawable != null ? pm.M(48.0f) : 0);
        boolean z = md6.a0;
        coa coaVar = this.a;
        if (z) {
            ((ViewGroup.MarginLayoutParams) coaVar.getLayoutParams()).leftMargin = M3;
        } else {
            ((ViewGroup.MarginLayoutParams) coaVar.getLayoutParams()).rightMargin = M3;
        }
        coaVar.requestLayout();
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
        fse fseVar = this.c;
        fseVar.setVisibility(0);
        fseVar.setText(str2);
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
            ave aveVar = this.n;
            Paint c = aveVar != null ? aveVar.c("paintDivider") : eve.h0;
            if (c == null) {
                c = eve.h0;
            }
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, c);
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
        fse fseVar = this.b;
        boolean z = fseVar.b(x - fseVar.getLeft(), ((int) motionEvent.getY()) - fseVar.getTop()) != null;
        if (!z) {
            int x2 = (int) motionEvent.getX();
            coa coaVar = this.a;
            z = coaVar.a(x2 - coaVar.getLeft(), ((int) motionEvent.getY()) - coaVar.getTop()) != null;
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

    @Override // xue
    public final void updateColors() {
        int i = eve.Rc;
        ave aveVar = this.n;
        int a = a(eve.u0(i, aveVar));
        coa coaVar = this.a;
        coaVar.setLinkTextColor(a);
        coaVar.setTextColor(eve.u0(eve.A6, aveVar));
        coaVar.invalidate();
        int a2 = a(eve.u0(i, aveVar));
        fse fseVar = this.b;
        fseVar.setLinkTextColor(a2);
        int i2 = eve.t6;
        fseVar.setTextColor(eve.u0(i2, aveVar));
        this.c.setTextColor(eve.u0(i2, aveVar));
        fseVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public gse(ave aveVar, Context context, boolean z) {
        this(23, aveVar, context, z, false);
    }
}

// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j1b extends FrameLayout implements xue {
    public final TextView H;
    public final TextView I;
    public final xm8 J;
    public final ImageView K;
    public AnimatorSet L;
    public final byte a;
    public final k27 b;
    public final TextView c;
    public final vf0 d;
    public final cg2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public jpd r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public j1b(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        vf0 vf0Var = new vf0(context);
        this.d = vf0Var;
        vf0Var.setAspectFit(true);
        vf0Var.setLayerNum(1);
        boolean z = md6.a0;
        addView(vf0Var, f2i.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = eve.Ei;
                km9 d0 = eve.d0(eve.v0(null, i2, false), 1, -1);
                bwe M = fwe.M(i2);
                imageView.setBackground(d0);
                fwe.j(imageView, d0, null, M, null);
            }
            if (i == 1) {
                int i3 = eve.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                fwe.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(md6.M0(2131754834, null));
                addView(imageView, f2i.e(40, 40, (md6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                fwe.s(imageView2, i3, null, mode);
                addView(imageView2, f2i.h(58.0f, 58.0f, 8388613));
                cg2 cg2Var = new cg2(21, null, context);
                this.e = cg2Var;
                cg2Var.b(-1, eve.X5, eve.e7);
                cg2Var.setDrawUnchecked(false);
                cg2Var.setDrawBackgroundAsArc(3);
                addView(cg2Var, f2i.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                fwe.s(imageView, eve.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = md6.a0;
                addView(imageView, f2i.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(2131754479, null));
        fwe.X(textView, eve.Bi, null);
        int i4 = eve.xi;
        int v0 = eve.v0(null, i4, false);
        int i5 = eve.zi;
        km9 d = wue.d(v0, eve.v0(null, i5, false), 14.0f);
        bwe M2 = fwe.M(i4);
        bwe M3 = fwe.M(i5);
        textView.setBackground(d);
        fwe.j(textView, d, M2, M3, null);
        textView.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        textView.setGravity(17);
        textView.setOnClickListener(new t20(this, (byte) 16));
        frameLayout.addView(textView, f2i.h(-2.0f, 28.0f, (md6.a0 ? 3 : 5) | 16));
        bai.a(textView);
        TextView textView2 = new TextView(context);
        this.I = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(md6.M0(2131744238, null));
        fwe.X(textView2, eve.Ai, null);
        km9 d2 = wue.d(0, eve.v0(null, i4, false) & 452984831, 14.0f);
        bwe g = fwe.g(i4, 26);
        textView2.setBackground(d2);
        fwe.j(textView2, d2, null, g, null);
        textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new t20(this, (byte) 16));
        frameLayout.addView(textView2, f2i.i(-2.0f, 32.0f, (md6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        bai.a(textView2);
        xm8 xm8Var = new xm8(pm.M(4.0f), null, context, false);
        this.J = xm8Var;
        xm8Var.setIcon(R.raw.unlock_icon);
        xm8Var.b(md6.M0(2131743227, null), new t20(this, (byte) 16), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xm8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = pm.M(1.0f);
            marginLayoutParams.topMargin = pm.M(1.0f);
            int M4 = pm.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) xm8Var.getTextView().getLayoutParams()).leftMargin = pm.M(3.0f);
            xm8Var.getChildAt(0).setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.J, f2i.h(-2.0f, 28.0f, (md6.a0 ? 3 : 5) | 16));
        bai.a(this.J);
        this.y.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        addView(this.y, f2i.d(-2, -1.0f, md6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new baa(this, (byte) 18));
        k27 k27Var = new k27(context, (byte) 9);
        this.b = k27Var;
        jq7.i(k27Var);
        fwe.X(k27Var, eve.A6, null);
        k27Var.setTextSize(1, 16.0f);
        k27Var.setTypeface(pm.o());
        k27Var.setLines(1);
        k27Var.setMaxLines(1);
        k27Var.setSingleLine(true);
        k27Var.setEllipsize(TextUtils.TruncateAt.END);
        k27Var.setGravity(f2i.y());
        addView(k27Var, f2i.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        fwe.X(textView3, eve.t6, null);
        qm8.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(f2i.y());
        addView(textView3, f2i.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.K = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            fwe.s(imageView3, eve.s6, null, PorterDuff.Mode.SRC_IN);
            int i6 = eve.c6;
            km9 d02 = eve.d0(eve.v0(null, i6, false), 1, -1);
            bwe M5 = fwe.M(i6);
            imageView3.setBackground(d02);
            fwe.j(imageView3, d02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = md6.a0;
            addView(imageView3, f2i.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
        }
        e(0);
    }

    public final boolean a() {
        byte b = this.a;
        if (b == 1) {
            return this.e.a.q;
        }
        if (b == 3) {
            if (this.h.getVisibility() != 0) {
                return false;
            }
        } else if (!this.x || this.y.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.g6));
    }

    public final void b(boolean z, boolean z2) {
        byte b = this.a;
        if (b == 1) {
            this.e.a(z, z2);
            return;
        }
        if (b == 3) {
            ImageView imageView = this.h;
            if (z2) {
                imageView.animate().cancel();
                imageView.animate().setListener(new h1b(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
                return;
            }
            imageView.setVisibility(z ? 0 : 4);
            if (z) {
                imageView.setAlpha(1.0f);
                imageView.setScaleX(1.0f);
                imageView.setScaleY(1.0f);
                return;
            } else {
                imageView.setAlpha(0.0f);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                return;
            }
        }
        if (this.x) {
            FrameLayout frameLayout = this.y;
            if (z2) {
                frameLayout.animate().cancel();
                frameLayout.animate().setListener(new h1b(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
                return;
            }
            frameLayout.setVisibility(z ? 0 : 4);
            if (z) {
                frameLayout.setAlpha(1.0f);
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(1.0f);
            } else {
                frameLayout.setAlpha(0.0f);
                frameLayout.setScaleX(0.1f);
                frameLayout.setScaleY(0.1f);
            }
        }
    }

    public final void c(final boolean z) {
        float f;
        final byte b = 1;
        if (this.a == 1) {
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            final byte b2 = 2;
            final byte b3 = 0;
            float[] fArr = {f, f2};
            float f4 = 0.66f;
            if (z) {
                f3 = 0.66f;
                f4 = 1.0f;
            }
            float[] fArr2 = {f4, f3};
            ImageView imageView = this.n;
            imageView.setVisibility(0);
            ViewPropertyAnimator duration = imageView.animate().alpha(fArr[0]).scaleX(fArr2[0]).scaleY(fArr2[0]).setDuration(200L);
            q33 q33Var = tt3.a;
            duration.setInterpolator(q33Var).withEndAction(new Runnable(this) { // from class: g1b
                public final /* synthetic */ j1b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    j1b j1bVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                j1bVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                j1bVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                j1bVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(q33Var).withEndAction(new Runnable(this) { // from class: g1b
                    public final /* synthetic */ j1b b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        j1b j1bVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    j1bVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    j1bVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    j1bVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(q33Var).withEndAction(new Runnable(this) { // from class: g1b
                    public final /* synthetic */ j1b b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        j1b j1bVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    j1bVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    j1bVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    j1bVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            }
        }
    }

    public final void d(jpd jpdVar, boolean z, boolean z2) {
        jpd jpdVar2;
        dsb dsbVar;
        this.f = z;
        this.r = jpdVar;
        this.s = z2;
        vf0 vf0Var = this.d;
        vf0Var.setVisibility(0);
        k27 k27Var = this.b;
        k27Var.setTranslationY(0.0f);
        k27Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            k27Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            vf0Var.setAlpha(0.5f);
        } else {
            k27Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            vf0Var.setAlpha(1.0f);
        }
        boolean z4 = jpdVar.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        vf0Var.setColorFilter(null);
        ArrayList<dsb> arrayList = jpdVar.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            jpdVar2 = jpdVar;
            textView.setText(md6.G(0, jpdVar2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            vf0Var.setImageDrawable(null);
            if (jpdVar2.set.thumb_document_id != 0) {
                en.g(yhf.w0).b(jpdVar2.set.thumb_document_id, new e57(this, (byte) 2));
            }
        } else {
            textView.setText(md6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    dsbVar = null;
                    break;
                }
                dsbVar = arrayList.get(i);
                if (dsbVar != null && dsbVar.id == jpdVar.set.thumb_document_id) {
                    break;
                } else {
                    i++;
                }
            }
            if (dsbVar == null) {
                dsbVar = arrayList.get(0);
            }
            dsb dsbVar2 = dsbVar;
            a3i.e(1);
            TLObject y = sc4.y(jpdVar.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = dsbVar2;
            }
            aeb f = iuh.f(jpdVar.set.thumbs, eve.U6, 1.0f, false);
            boolean z5 = y instanceof dsb;
            vo5 c = z5 ? vo5.c(sc4.y(dsbVar2.thumbs, 90, false, null, false), dsbVar2) : vo5.k((qnc) y, dsbVar2, jpdVar.set.thumb_version);
            String concat = "50_50".concat(!a3i.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (n57.W2(dsbVar2, true) || n57.b5(dsbVar2))) {
                if (f != null) {
                    vf0Var.q(vo5.b(dsbVar2), concat, f, jpdVar);
                    jpdVar2 = jpdVar;
                } else {
                    vf0Var.j(vo5.b(dsbVar2), concat, c, null, 0, jpdVar);
                    jpdVar2 = jpdVar;
                }
                if (n57.P4(dsbVar2)) {
                    vf0Var.setColorFilter(eve.p3);
                }
            } else {
                jpdVar2 = jpdVar;
                if (c == null || c.p != 1) {
                    vf0Var.n(c, concat, "webp", f, jpdVar2);
                } else {
                    vf0Var.n(c, concat, "tgs", f, jpdVar2);
                }
            }
        }
        if (this.s) {
            textView.setText((jpdVar2.set.emojis ? "t.me/addemoji/" : "t.me/addstickers/") + jpdVar2.set.short_name);
        }
    }

    public final void e(int i) {
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
        }
        byte b = 16;
        xm8 xm8Var = this.J;
        if (i == 1) {
            xm8Var.b(md6.M0(2131743227, null), new t20(this, b), false);
        } else if (i == 2) {
            xm8Var.b(md6.M0(2131745610, null), new t20(this, b), false);
        }
        xm8Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.H;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.I;
        textView2.setEnabled(z2);
        xm8Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        xm8Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        xm8Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        xm8Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + pm.M(26.0f);
        boolean z3 = md6.a0;
        TextView textView3 = this.c;
        k27 k27Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) k27Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) k27Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public jpd getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (md6.a0 ? pm.M(71.0f) : 0), getHeight() - 1, eve.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        cg2 cg2Var = this.e;
        if (cg2Var == null || !cg2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout;
        ImageView imageView;
        Drawable background = getBackground();
        Rect rect = this.w;
        if (background != null && (imageView = this.h) != null) {
            imageView.getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        if (getBackground() != null && this.x && (frameLayout = this.y) != null) {
            frameLayout.getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setChecked(boolean z) {
        b(z, true);
    }

    public void setDeleteAction(View.OnClickListener onClickListener) {
        ImageView imageView = this.K;
        if (imageView != null) {
            imageView.setVisibility(onClickListener == null ? 8 : 0);
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setNeedDivider(boolean z) {
        this.f = z;
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.n.setOnTouchListener(onTouchListener);
    }

    public void setReorderable(boolean z) {
        c(z);
    }

    @Override // xue
    public final void updateColors() {
    }
}

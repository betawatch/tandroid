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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j6b extends FrameLayout implements tue {
    public final TextView H;
    public final TextView I;
    public final xp8 J;
    public final ImageView K;
    public AnimatorSet L;
    public final byte a;
    public final s47 b;
    public final TextView c;
    public final wf0 d;
    public final xg2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public dpd r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public j6b(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        wf0Var.setAspectFit(true);
        wf0Var.setLayerNum(1);
        boolean z = rf6.a0;
        addView(wf0Var, g2i.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = ave.Ei;
                rq9 d0 = ave.d0(ave.v0(null, i2, false), 1, -1);
                xve M = bwe.M(i2);
                imageView.setBackground(d0);
                bwe.j(imageView, d0, null, M, null);
            }
            if (i == 1) {
                int i3 = ave.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                bwe.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(rf6.M0(2131754834, null));
                addView(imageView, g2i.e(40, 40, (rf6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                bwe.s(imageView2, i3, null, mode);
                addView(imageView2, g2i.h(58.0f, 58.0f, 8388613));
                xg2 xg2Var = new xg2(21, null, context);
                this.e = xg2Var;
                xg2Var.b(-1, ave.X5, ave.e7);
                xg2Var.setDrawUnchecked(false);
                xg2Var.setDrawBackgroundAsArc(3);
                addView(xg2Var, g2i.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                bwe.s(imageView, ave.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = rf6.a0;
                addView(imageView, g2i.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131754479, null));
        bwe.X(textView, ave.Bi, null);
        int i4 = ave.xi;
        int v0 = ave.v0(null, i4, false);
        int i5 = ave.zi;
        rq9 d = sue.d(v0, ave.v0(null, i5, false), 14.0f);
        xve M2 = bwe.M(i4);
        xve M3 = bwe.M(i5);
        textView.setBackground(d);
        bwe.j(textView, d, M2, M3, null);
        textView.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        textView.setGravity(17);
        textView.setOnClickListener(new u20(this, (byte) 16));
        frameLayout.addView(textView, g2i.h(-2.0f, 28.0f, (rf6.a0 ? 3 : 5) | 16));
        u8i.a(textView);
        TextView textView2 = new TextView(context);
        this.I = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(rf6.M0(2131744273, null));
        bwe.X(textView2, ave.Ai, null);
        rq9 d2 = sue.d(0, ave.v0(null, i4, false) & 452984831, 14.0f);
        xve g = bwe.g(i4, 26);
        textView2.setBackground(d2);
        bwe.j(textView2, d2, null, g, null);
        textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new u20(this, (byte) 16));
        frameLayout.addView(textView2, g2i.i(-2.0f, 32.0f, (rf6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        u8i.a(textView2);
        xp8 xp8Var = new xp8(pm.M(4.0f), null, context, false);
        this.J = xp8Var;
        xp8Var.setIcon(R.raw.unlock_icon);
        xp8Var.b(rf6.M0(2131743289, null), new u20(this, (byte) 16), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xp8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = pm.M(1.0f);
            marginLayoutParams.topMargin = pm.M(1.0f);
            int M4 = pm.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) xp8Var.getTextView().getLayoutParams()).leftMargin = pm.M(3.0f);
            xp8Var.getChildAt(0).setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.J, g2i.h(-2.0f, 28.0f, (rf6.a0 ? 3 : 5) | 16));
        u8i.a(this.J);
        this.y.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        addView(this.y, g2i.d(-2, -1.0f, rf6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new nea(this, (byte) 18));
        s47 s47Var = new s47(context, (byte) 9);
        this.b = s47Var;
        ws7.i(s47Var);
        bwe.X(s47Var, ave.A6, null);
        s47Var.setTextSize(1, 16.0f);
        s47Var.setTypeface(pm.o());
        s47Var.setLines(1);
        s47Var.setMaxLines(1);
        s47Var.setSingleLine(true);
        s47Var.setEllipsize(TextUtils.TruncateAt.END);
        s47Var.setGravity(g2i.y());
        addView(s47Var, g2i.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        bwe.X(textView3, ave.t6, null);
        qp8.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(g2i.y());
        addView(textView3, g2i.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.K = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            bwe.s(imageView3, ave.s6, null, PorterDuff.Mode.SRC_IN);
            int i6 = ave.c6;
            rq9 d02 = ave.d0(ave.v0(null, i6, false), 1, -1);
            xve M5 = bwe.M(i6);
            imageView3.setBackground(d02);
            bwe.j(imageView3, d02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = rf6.a0;
            addView(imageView3, g2i.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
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

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.g6));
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
                imageView.animate().setListener(new h6b(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
                frameLayout.animate().setListener(new h6b(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
            t43 t43Var = dv3.a;
            duration.setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: g6b
                public final /* synthetic */ j6b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    j6b j6bVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                j6bVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                j6bVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                j6bVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: g6b
                    public final /* synthetic */ j6b b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        j6b j6bVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    j6bVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    j6bVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    j6bVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: g6b
                    public final /* synthetic */ j6b b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        j6b j6bVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    j6bVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    j6bVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    j6bVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            }
        }
    }

    public final void d(dpd dpdVar, boolean z, boolean z2) {
        dpd dpdVar2;
        TLRPC.Document document;
        this.f = z;
        this.r = dpdVar;
        this.s = z2;
        wf0 wf0Var = this.d;
        wf0Var.setVisibility(0);
        s47 s47Var = this.b;
        s47Var.setTranslationY(0.0f);
        s47Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            s47Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            wf0Var.setAlpha(0.5f);
        } else {
            s47Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            wf0Var.setAlpha(1.0f);
        }
        boolean z4 = dpdVar.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        wf0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = dpdVar.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            dpdVar2 = dpdVar;
            textView.setText(rf6.G(0, dpdVar2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            wf0Var.setImageDrawable(null);
            if (dpdVar2.set.thumb_document_id != 0) {
                en.g(zhf.w0).b(dpdVar2.set.thumb_document_id, new q77(this, (byte) 2));
            }
        } else {
            textView.setText(rf6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    document = null;
                    break;
                }
                document = arrayList.get(i);
                if (document != null && document.id == dpdVar.set.thumb_document_id) {
                    break;
                } else {
                    i++;
                }
            }
            if (document == null) {
                document = arrayList.get(0);
            }
            TLRPC.Document document2 = document;
            a3i.e(1);
            TLObject y = le4.y(dpdVar.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document2;
            }
            ijb d = lr3.d(dpdVar.set.thumbs, ave.U6, 1.0f, false);
            boolean z5 = y instanceof TLRPC.Document;
            tq5 d2 = z5 ? tq5.d(le4.y(document2.thumbs, 90, false, null, false), document2) : tq5.k((TLRPC.PhotoSize) y, document2, dpdVar.set.thumb_version);
            String concat = "50_50".concat(!a3i.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (z77.W2(document2, true) || z77.b5(document2))) {
                if (d != null) {
                    wf0Var.q(tq5.c(document2), concat, d, dpdVar);
                    dpdVar2 = dpdVar;
                } else {
                    wf0Var.j(tq5.c(document2), concat, d2, null, 0, dpdVar);
                    dpdVar2 = dpdVar;
                }
                if (z77.P4(document2)) {
                    wf0Var.setColorFilter(ave.p3);
                }
            } else {
                dpdVar2 = dpdVar;
                if (d2 == null || d2.p != 1) {
                    wf0Var.o(d2, concat, "webp", d, dpdVar2);
                } else {
                    wf0Var.o(d2, concat, "tgs", d, dpdVar2);
                }
            }
        }
        if (this.s) {
            textView.setText((dpdVar2.set.emojis ? "t.me/addemoji/" : "t.me/addstickers/") + dpdVar2.set.short_name);
        }
    }

    public final void e(int i) {
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
        }
        byte b = 16;
        xp8 xp8Var = this.J;
        if (i == 1) {
            xp8Var.b(rf6.M0(2131743289, null), new u20(this, b), false);
        } else if (i == 2) {
            xp8Var.b(rf6.M0(2131745610, null), new u20(this, b), false);
        }
        xp8Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.H;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.I;
        textView2.setEnabled(z2);
        xp8Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        xp8Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        xp8Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        xp8Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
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
        boolean z3 = rf6.a0;
        TextView textView3 = this.c;
        s47 s47Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) s47Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) s47Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public dpd getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (rf6.a0 ? pm.M(71.0f) : 0), getHeight() - 1, ave.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xg2 xg2Var = this.e;
        if (xg2Var == null || !xg2Var.a.q) {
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

    @Override // tue
    public final void updateColors() {
    }
}

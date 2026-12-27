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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class amb extends FrameLayout implements ypd {
    public final TextView H;
    public final TextView I;
    public final n09 J;
    public final ImageView K;
    public AnimatorSet L;
    public final byte a;
    public final rh9 b;
    public final TextView c;
    public final vg0 d;
    public final vk2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public amb(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setAspectFit(true);
        vg0Var.setLayerNum(1);
        boolean z = oo6.a0;
        addView(vg0Var, hyg.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = fqd.Ei;
                f3a d0 = fqd.d0(fqd.v0(null, i2, false), 1, -1);
                drd M = hrd.M(i2);
                imageView.setBackground(d0);
                hrd.j(imageView, d0, null, M, null);
            }
            if (i == 1) {
                int i3 = fqd.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                hrd.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(oo6.M0(2131754834, null));
                addView(imageView, hyg.e(40, 40, (oo6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                hrd.s(imageView2, i3, null, mode);
                addView(imageView2, hyg.h(58.0f, 58.0f, 8388613));
                vk2 vk2Var = new vk2(21, null, context);
                this.e = vk2Var;
                vk2Var.b(-1, fqd.X5, fqd.e7);
                vk2Var.setDrawUnchecked(false);
                vk2Var.setDrawBackgroundAsArc(3);
                addView(vk2Var, hyg.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                hrd.s(imageView, fqd.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = oo6.a0;
                addView(imageView, hyg.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setText(oo6.M0(2131754479, null));
        hrd.X(textView, fqd.Bi, null);
        int i4 = fqd.xi;
        int v0 = fqd.v0(null, i4, false);
        int i5 = fqd.zi;
        f3a d = xpd.d(v0, fqd.v0(null, i5, false), 14.0f);
        drd M2 = hrd.M(i4);
        drd M3 = hrd.M(i5);
        textView.setBackground(d);
        hrd.j(textView, d, M2, M3, null);
        textView.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        textView.setGravity(17);
        byte b = 15;
        textView.setOnClickListener(new o30(this, b));
        frameLayout.addView(textView, hyg.h(-2.0f, 28.0f, (oo6.a0 ? 3 : 5) | 16));
        y4h.a(textView);
        TextView textView2 = new TextView(context);
        this.I = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setText(oo6.M0(2131744308, null));
        hrd.X(textView2, fqd.Ai, null);
        f3a d2 = xpd.d(0, fqd.v0(null, i4, false) & 452984831, 14.0f);
        drd g = hrd.g(i4, 26);
        textView2.setBackground(d2);
        hrd.j(textView2, d2, null, g, null);
        textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new o30(this, b));
        frameLayout.addView(textView2, hyg.i(-2.0f, 32.0f, (oo6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        y4h.a(textView2);
        n09 n09Var = new n09(an.M(4.0f), null, context, false);
        this.J = n09Var;
        n09Var.setIcon(R.raw.unlock_icon);
        n09Var.b(oo6.M0(2131743325, null), new o30(this, b), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n09Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = an.M(1.0f);
            marginLayoutParams.topMargin = an.M(1.0f);
            int M4 = an.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) n09Var.getTextView().getLayoutParams()).leftMargin = an.M(3.0f);
            n09Var.getChildAt(0).setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.J, hyg.h(-2.0f, 28.0f, (oo6.a0 ? 3 : 5) | 16));
        y4h.a(this.J);
        this.y.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        addView(this.y, hyg.d(-2, -1.0f, oo6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new nsa(this, (byte) 18));
        rh9 rh9Var = new rh9(context, (byte) 4);
        this.b = rh9Var;
        q28.i(rh9Var);
        hrd.X(rh9Var, fqd.A6, null);
        rh9Var.setTextSize(1, 16.0f);
        rh9Var.setTypeface(an.o());
        rh9Var.setLines(1);
        rh9Var.setMaxLines(1);
        rh9Var.setSingleLine(true);
        rh9Var.setEllipsize(TextUtils.TruncateAt.END);
        rh9Var.setGravity(hyg.y());
        addView(rh9Var, hyg.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        hrd.X(textView3, fqd.t6, null);
        g09.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(hyg.y());
        addView(textView3, hyg.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.K = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            hrd.s(imageView3, fqd.s6, null, PorterDuff.Mode.SRC_IN);
            int i6 = fqd.c6;
            f3a d02 = fqd.d0(fqd.v0(null, i6, false), 1, -1);
            drd M5 = hrd.M(i6);
            imageView3.setBackground(d02);
            hrd.j(imageView3, d02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = oo6.a0;
            addView(imageView3, hyg.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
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

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.g6));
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
                imageView.animate().setListener(new ylb(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
                frameLayout.animate().setListener(new ylb(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
            c93 c93Var = sz3.a;
            duration.setInterpolator(c93Var).withEndAction(new Runnable(this) { // from class: xlb
                public final /* synthetic */ amb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    amb ambVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                ambVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                ambVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                ambVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(c93Var).withEndAction(new Runnable(this) { // from class: xlb
                    public final /* synthetic */ amb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        amb ambVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    ambVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    ambVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    ambVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(c93Var).withEndAction(new Runnable(this) { // from class: xlb
                    public final /* synthetic */ amb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        amb ambVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    ambVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    ambVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    ambVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            }
        }
    }

    public final void d(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        TLRPC.Document document;
        this.f = z;
        this.r = tL_messages_stickerSet;
        this.s = z2;
        vg0 vg0Var = this.d;
        vg0Var.setVisibility(0);
        rh9 rh9Var = this.b;
        rh9Var.setTranslationY(0.0f);
        rh9Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            rh9Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            vg0Var.setAlpha(0.5f);
        } else {
            rh9Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            vg0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        vg0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            textView.setText(oo6.G(0, tL_messages_stickerSet2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            vg0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                pn.g(aee.w0).b(tL_messages_stickerSet2.set.thumb_document_id, new xg7(this, (byte) 2));
            }
        } else {
            textView.setText(oo6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    document = null;
                    break;
                }
                document = arrayList.get(i);
                if (document != null && document.id == tL_messages_stickerSet.set.thumb_document_id) {
                    break;
                } else {
                    i++;
                }
            }
            if (document == null) {
                document = arrayList.get(0);
            }
            TLRPC.Document document2 = document;
            gl6.e(1);
            TLObject y = gk4.y(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document2;
            }
            czb d = aw3.d(tL_messages_stickerSet.set.thumbs, fqd.U6, 1.0f, false);
            boolean z5 = y instanceof TLRPC.Document;
            mz5 c = z5 ? mz5.c(gk4.y(document2.thumbs, 90, false, null, false), document2) : mz5.k((TLRPC.PhotoSize) y, document2, tL_messages_stickerSet.set.thumb_version);
            String concat = "50_50".concat(!gl6.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (hh7.U2(document2, true) || hh7.Z4(document2))) {
                if (d != null) {
                    vg0Var.q(mz5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    vg0Var.j(mz5.b(document2), concat, c, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (hh7.N4(document2)) {
                    vg0Var.setColorFilter(fqd.p3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (c == null || c.p != 1) {
                    vg0Var.o(c, concat, "webp", d, tL_messages_stickerSet2);
                } else {
                    vg0Var.o(c, concat, "tgs", d, tL_messages_stickerSet2);
                }
            }
        }
        if (this.s) {
            textView.setText((tL_messages_stickerSet2.set.emojis ? "t.me/addemoji/" : "t.me/addstickers/") + tL_messages_stickerSet2.set.short_name);
        }
    }

    public final void e(int i) {
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
        }
        byte b = 15;
        n09 n09Var = this.J;
        if (i == 1) {
            n09Var.b(oo6.M0(2131743325, null), new o30(this, b), false);
        } else if (i == 2) {
            n09Var.b(oo6.M0(2131745643, null), new o30(this, b), false);
        }
        n09Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.H;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.I;
        textView2.setEnabled(z2);
        n09Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        n09Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        n09Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        n09Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + an.M(26.0f);
        boolean z3 = oo6.a0;
        TextView textView3 = this.c;
        rh9 rh9Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) rh9Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) rh9Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (oo6.a0 ? an.M(71.0f) : 0), getHeight() - 1, fqd.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        vk2 vk2Var = this.e;
        if (vk2Var == null || !vk2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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

    @Override // ypd
    public final void updateColors() {
    }
}

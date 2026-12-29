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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kdb extends FrameLayout implements rle {
    public final TextView H;
    public final TextView I;
    public final uu8 J;
    public final ImageView K;
    public AnimatorSet L;
    public final byte a;
    public final r87 b;
    public final TextView c;
    public final cg0 d;
    public final ki2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public kdb(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.setAspectFit(true);
        cg0Var.setLayerNum(1);
        boolean z = fj6.a0;
        addView(cg0Var, euh.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = yle.Ei;
                qw9 d0 = yle.d0(yle.v0(null, i2, false), 1, -1);
                wme M = ane.M(i2);
                imageView.setBackground(d0);
                ane.j(imageView, d0, null, M, null);
            }
            if (i == 1) {
                int i3 = yle.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                ane.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(fj6.M0(2131754834, null));
                addView(imageView, euh.e(40, 40, (fj6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                ane.s(imageView2, i3, null, mode);
                addView(imageView2, euh.h(58.0f, 58.0f, 8388613));
                ki2 ki2Var = new ki2(21, null, context);
                this.e = ki2Var;
                ki2Var.b(-1, yle.X5, yle.e7);
                ki2Var.setDrawUnchecked(false);
                ki2Var.setDrawBackgroundAsArc(3);
                addView(ki2Var, euh.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                ane.s(imageView, yle.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = fj6.a0;
                addView(imageView, euh.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131754479, null));
        ane.X(textView, yle.Bi, null);
        int i4 = yle.xi;
        int v0 = yle.v0(null, i4, false);
        int i5 = yle.zi;
        qw9 d = qle.d(v0, yle.v0(null, i5, false), 14.0f);
        wme M2 = ane.M(i4);
        wme M3 = ane.M(i5);
        textView.setBackground(d);
        ane.j(textView, d, M2, M3, null);
        textView.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        textView.setGravity(17);
        textView.setOnClickListener(new z20(this, (byte) 16));
        frameLayout.addView(textView, euh.h(-2.0f, 28.0f, (fj6.a0 ? 3 : 5) | 16));
        u0i.a(textView);
        TextView textView2 = new TextView(context);
        this.I = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setText(fj6.M0(2131744275, null));
        ane.X(textView2, yle.Ai, null);
        qw9 d2 = qle.d(0, yle.v0(null, i4, false) & 452984831, 14.0f);
        wme g = ane.g(i4, 26);
        textView2.setBackground(d2);
        ane.j(textView2, d2, null, g, null);
        textView2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new z20(this, (byte) 16));
        frameLayout.addView(textView2, euh.i(-2.0f, 32.0f, (fj6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        u0i.a(textView2);
        uu8 uu8Var = new uu8(nm.M(4.0f), null, context, false);
        this.J = uu8Var;
        uu8Var.setIcon(R.raw.unlock_icon);
        uu8Var.b(fj6.M0(2131743291, null), new z20(this, (byte) 16), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uu8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = nm.M(1.0f);
            marginLayoutParams.topMargin = nm.M(1.0f);
            int M4 = nm.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) uu8Var.getTextView().getLayoutParams()).leftMargin = nm.M(3.0f);
            uu8Var.getChildAt(0).setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.J, euh.h(-2.0f, 28.0f, (fj6.a0 ? 3 : 5) | 16));
        u0i.a(this.J);
        this.y.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        addView(this.y, euh.d(-2, -1.0f, fj6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new yka(this, (byte) 18));
        r87 r87Var = new r87(context, (byte) 9);
        this.b = r87Var;
        ex7.i(r87Var);
        ane.X(r87Var, yle.A6, null);
        r87Var.setTextSize(1, 16.0f);
        r87Var.setTypeface(nm.o());
        r87Var.setLines(1);
        r87Var.setMaxLines(1);
        r87Var.setSingleLine(true);
        r87Var.setEllipsize(TextUtils.TruncateAt.END);
        r87Var.setGravity(euh.y());
        addView(r87Var, euh.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        ane.X(textView3, yle.t6, null);
        nu8.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(euh.y());
        addView(textView3, euh.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.K = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            ane.s(imageView3, yle.s6, null, PorterDuff.Mode.SRC_IN);
            int i6 = yle.c6;
            qw9 d02 = yle.d0(yle.v0(null, i6, false), 1, -1);
            wme M5 = ane.M(i6);
            imageView3.setBackground(d02);
            ane.j(imageView3, d02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = fj6.a0;
            addView(imageView3, euh.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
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

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.g6));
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
                imageView.animate().setListener(new idb(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
                frameLayout.animate().setListener(new idb(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
            i63 i63Var = tw3.a;
            duration.setInterpolator(i63Var).withEndAction(new Runnable(this) { // from class: hdb
                public final /* synthetic */ kdb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    kdb kdbVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                kdbVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                kdbVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                kdbVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(i63Var).withEndAction(new Runnable(this) { // from class: hdb
                    public final /* synthetic */ kdb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        kdb kdbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    kdbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    kdbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    kdbVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(i63Var).withEndAction(new Runnable(this) { // from class: hdb
                    public final /* synthetic */ kdb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        kdb kdbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    kdbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    kdbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    kdbVar.h.setVisibility(8);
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
        cg0 cg0Var = this.d;
        cg0Var.setVisibility(0);
        r87 r87Var = this.b;
        r87Var.setTranslationY(0.0f);
        r87Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            r87Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            cg0Var.setAlpha(0.5f);
        } else {
            r87Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            cg0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        cg0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            textView.setText(fj6.G(0, tL_messages_stickerSet2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            cg0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                cn.g(t9f.w0).b(tL_messages_stickerSet2.set.thumb_document_id, new tb7(this, (byte) 2));
            }
        } else {
            textView.setText(fj6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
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
            tuh.e(1);
            TLObject y = pg4.y(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document2;
            }
            tqb d = bt3.d(tL_messages_stickerSet.set.thumbs, yle.U6, 1.0f, false);
            boolean z5 = y instanceof TLRPC.Document;
            au5 c = z5 ? au5.c(pg4.y(document2.thumbs, 90, false, null, false), document2) : au5.k((TLRPC.PhotoSize) y, document2, tL_messages_stickerSet.set.thumb_version);
            String concat = "50_50".concat(!tuh.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (dc7.W2(document2, true) || dc7.b5(document2))) {
                if (d != null) {
                    cg0Var.q(au5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    cg0Var.i(au5.b(document2), concat, c, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (dc7.P4(document2)) {
                    cg0Var.setColorFilter(yle.p3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (c == null || c.p != 1) {
                    cg0Var.o(c, concat, "webp", d, tL_messages_stickerSet2);
                } else {
                    cg0Var.o(c, concat, "tgs", d, tL_messages_stickerSet2);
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
        byte b = 16;
        uu8 uu8Var = this.J;
        if (i == 1) {
            uu8Var.b(fj6.M0(2131743291, null), new z20(this, b), false);
        } else if (i == 2) {
            uu8Var.b(fj6.M0(2131745610, null), new z20(this, b), false);
        }
        uu8Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.H;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.I;
        textView2.setEnabled(z2);
        uu8Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        uu8Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        uu8Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        uu8Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + nm.M(26.0f);
        boolean z3 = fj6.a0;
        TextView textView3 = this.c;
        r87 r87Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) r87Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) r87Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (fj6.a0 ? nm.M(71.0f) : 0), getHeight() - 1, yle.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ki2 ki2Var = this.e;
        if (ki2Var == null || !ki2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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

    @Override // rle
    public final void updateColors() {
    }
}

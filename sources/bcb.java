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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bcb extends FrameLayout implements fwb {
    public final TextView E;
    public final TextView F;
    public final ps8 G;
    public final ImageView H;
    public AnimatorSet I;
    public final byte a;
    public final j99 b;
    public final TextView c;
    public final lf0 d;
    public final mi2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: Multi-variable type inference failed */
    public bcb(Context context, int i) {
        super(context);
        this.w = new Rect();
        this.a = i;
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.setAspectFit(true);
        lf0Var.setLayerNum(1);
        boolean z = kh6.a0;
        addView(lf0Var, k1f.d(40, 40.0f, (z ? 5 : 3) | 48, z ? 0.0f : 13.0f, 9.0f, z ? 13.0f : 0.0f, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i2 = nwb.Ki;
                pg0 f0 = nwb.f0(nwb.x0(null, i2, false), 1, -1);
                hxb M = lxb.M(i2);
                imageView.setBackground(f0);
                lxb.j(imageView, f0, null, M, null);
            }
            if (i == 1) {
                int i3 = nwb.Ji;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                lxb.s(imageView, i3, null, mode);
                imageView.setImageResource(R.drawable.msg_actions);
                imageView.setContentDescription(kh6.M0(2131754834, null));
                addView(imageView, k1f.e(40, 40, (kh6.a0 ? 3 : 5) | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(R.drawable.list_reorder);
                lxb.s(imageView2, i3, null, mode);
                addView(imageView2, k1f.h(58.0f, 58.0f, 8388613));
                mi2 mi2Var = new mi2(21, null, context);
                this.e = mi2Var;
                mi2Var.b(-1, nwb.d6, nwb.k7);
                mi2Var.setDrawUnchecked(false);
                mi2Var.setDrawBackgroundAsArc(3);
                addView(mi2Var, k1f.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                lxb.s(imageView, nwb.Bi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.floating_check);
                boolean z2 = kh6.a0;
                addView(imageView, k1f.d(40, 40.0f, (z2 ? 3 : 5) | 48, z2 ? 10 : 0, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setText(kh6.M0(2131754479, null));
        lxb.X(textView, nwb.Hi, null);
        int i4 = nwb.Di;
        int x0 = nwb.x0(null, i4, false);
        int i5 = nwb.Fi;
        pg0 d = ewb.d(x0, nwb.x0(null, i5, false), 14.0f);
        hxb M2 = lxb.M(i4);
        hxb M3 = lxb.M(i5);
        textView.setBackground(d);
        lxb.j(textView, d, M2, M3, null);
        textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        textView.setGravity(17);
        byte b = 15;
        textView.setOnClickListener(new g20(this, b));
        frameLayout.addView(textView, k1f.h(-2.0f, 28.0f, (kh6.a0 ? 3 : 5) | 16));
        w7f.a(textView);
        TextView textView2 = new TextView(context);
        this.F = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(kh6.M0(2131744445, null));
        lxb.X(textView2, nwb.Gi, null);
        pg0 d2 = ewb.d(0, nwb.x0(null, i4, false) & 452984831, 14.0f);
        hxb g = lxb.g(i4, 26);
        textView2.setBackground(d2);
        lxb.j(textView2, d2, null, g, null);
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new g20(this, b));
        frameLayout.addView(textView2, k1f.i(-2.0f, 32.0f, (kh6.a0 ? 3 : 5) | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        w7f.a(textView2);
        ps8 ps8Var = new ps8(bm.M(4.0f), null, context, false);
        this.G = ps8Var;
        ps8Var.setIcon(R.raw.unlock_icon);
        ps8Var.b(kh6.M0(2131743464, null), new g20(this, b), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ps8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = bm.M(1.0f);
            marginLayoutParams.topMargin = bm.M(1.0f);
            int M4 = bm.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) ps8Var.getTextView().getLayoutParams()).leftMargin = bm.M(3.0f);
            ps8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.y.addView(this.G, k1f.h(-2.0f, 28.0f, (kh6.a0 ? 3 : 5) | 16));
        w7f.a(this.G);
        this.y.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        addView(this.y, k1f.d(-2, -1.0f, kh6.a0 ? 3 : 5, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new lra(this, (byte) 13));
        j99 j99Var = new j99(context, (byte) 4);
        this.b = j99Var;
        dv7.i(j99Var);
        lxb.X(j99Var, nwb.G6, null);
        j99Var.setTextSize(1, 16.0f);
        j99Var.setTypeface(bm.o());
        j99Var.setLines(1);
        j99Var.setMaxLines(1);
        j99Var.setSingleLine(true);
        j99Var.setEllipsize(TextUtils.TruncateAt.END);
        j99Var.setGravity(k1f.y());
        addView(j99Var, k1f.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        lxb.X(textView3, nwb.z6, null);
        js8.w(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(k1f.y());
        addView(textView3, k1f.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(R.drawable.msg_close);
            imageView3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            lxb.s(imageView3, nwb.y6, null, PorterDuff.Mode.SRC_IN);
            int i6 = nwb.i6;
            pg0 f02 = nwb.f0(nwb.x0(null, i6, false), 1, -1);
            hxb M5 = lxb.M(i6);
            imageView3.setBackground(f02);
            lxb.j(imageView3, f02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = kh6.a0;
            addView(imageView3, k1f.d(-2, -2.0f, (z3 ? 3 : 5) | 16, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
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

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.m6));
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
                imageView.animate().setListener(new zbb(this, z, (byte) 0)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
                frameLayout.animate().setListener(new zbb(this, z, (byte) 1)).alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.1f).scaleY(z ? 1.0f : 0.1f).setDuration(150L).start();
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
            t63 t63Var = pv3.a;
            duration.setInterpolator(t63Var).withEndAction(new Runnable(this) { // from class: ybb
                public final /* synthetic */ bcb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    boolean z2 = z;
                    bcb bcbVar = this.b;
                    switch (b4) {
                        case 0:
                            if (!z2) {
                                bcbVar.n.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (z2) {
                                bcbVar.y.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (z2) {
                                bcbVar.h.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(t63Var).withEndAction(new Runnable(this) { // from class: ybb
                    public final /* synthetic */ bcb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        boolean z2 = z;
                        bcb bcbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    bcbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    bcbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    bcbVar.h.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
            } else {
                ImageView imageView2 = this.h;
                imageView2.setVisibility(0);
                imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(t63Var).withEndAction(new Runnable(this) { // from class: ybb
                    public final /* synthetic */ bcb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        boolean z2 = z;
                        bcb bcbVar = this.b;
                        switch (b4) {
                            case 0:
                                if (!z2) {
                                    bcbVar.n.setVisibility(8);
                                    break;
                                }
                                break;
                            case 1:
                                if (z2) {
                                    bcbVar.y.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z2) {
                                    bcbVar.h.setVisibility(8);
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
        lf0 lf0Var = this.d;
        lf0Var.setVisibility(0);
        j99 j99Var = this.b;
        j99Var.setTranslationY(0.0f);
        j99Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            j99Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            lf0Var.setAlpha(0.5f);
        } else {
            j99Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            lf0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        this.y.setVisibility(z4 ? 0 : 8);
        this.h.setVisibility(this.x ? 8 : 0);
        lf0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        if (arrayList == null || arrayList.isEmpty()) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            textView.setText(kh6.G(0, tL_messages_stickerSet2.set.emojis ? "EmojiCount" : "Stickers", new Object[0]));
            lf0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                qm.g(njc.t0).b(tL_messages_stickerSet2.set.thumb_document_id, new fa7(this, (byte) 2));
            }
        } else {
            textView.setText(kh6.G(arrayList.size(), this.x ? "EmojiCount" : "Stickers", new Object[0]));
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
            be6.e(1);
            TLObject x = hf4.x(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document2;
            }
            tob d = vr3.d(tL_messages_stickerSet.set.thumbs, nwb.a7, 1.0f, false);
            boolean z5 = x instanceof TLRPC.Document;
            ws5 c = z5 ? ws5.c(hf4.x(document2.thumbs, 90, false, null, false), document2) : ws5.k((TLRPC.PhotoSize) x, document2, tL_messages_stickerSet.set.thumb_version);
            String concat = "50_50".concat(!be6.e(this.x ? 16388 : 1) ? "_firstframe" : "");
            if (z5 && (pa7.L2(document2, true) || pa7.N4(document2))) {
                if (d != null) {
                    lf0Var.q(ws5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    lf0Var.j(ws5.b(document2), concat, c, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (pa7.C4(document2)) {
                    lf0Var.setColorFilter(nwb.v3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (c == null || c.p != 1) {
                    lf0Var.o(c, concat, "webp", d, tL_messages_stickerSet2);
                } else {
                    lf0Var.o(c, concat, "tgs", d, tL_messages_stickerSet2);
                }
            }
        }
        if (this.s) {
            textView.setText((tL_messages_stickerSet2.set.emojis ? "t.me/addemoji/" : "t.me/addstickers/") + tL_messages_stickerSet2.set.short_name);
        }
    }

    public final void e(int i) {
        AnimatorSet animatorSet = this.I;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.I = null;
        }
        byte b = 15;
        ps8 ps8Var = this.G;
        if (i == 1) {
            ps8Var.b(kh6.M0(2131743464, null), new g20(this, b), false);
        } else if (i == 2) {
            ps8Var.b(kh6.M0(2131745745, null), new g20(this, b), false);
        }
        ps8Var.setEnabled(i == 1 || i == 2);
        boolean z = i == 3;
        TextView textView = this.E;
        textView.setEnabled(z);
        boolean z2 = i == 4;
        TextView textView2 = this.F;
        textView2.setEnabled(z2);
        ps8Var.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
        ps8Var.setScaleX((i == 1 || i == 2) ? 1.0f : 0.6f);
        ps8Var.setScaleY((i == 1 || i == 2) ? 1.0f : 0.6f);
        ps8Var.setVisibility((i == 1 || i == 2) ? 0 : 8);
        textView.setAlpha(i == 3 ? 1.0f : 0.0f);
        textView.setScaleX(i == 3 ? 1.0f : 0.6f);
        textView.setScaleY(i == 3 ? 1.0f : 0.6f);
        textView.setVisibility(i == 3 ? 0 : 8);
        textView2.setAlpha(i == 4 ? 1.0f : 0.0f);
        textView2.setScaleX(i == 4 ? 1.0f : 0.6f);
        textView2.setScaleY(i != 4 ? 0.6f : 1.0f);
        textView2.setVisibility(i != 4 ? 8 : 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), TLObject.FLAG_30);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + bm.M(26.0f);
        boolean z3 = kh6.a0;
        TextView textView3 = this.c;
        j99 j99Var = this.b;
        if (z3) {
            ((ViewGroup.MarginLayoutParams) j99Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
        } else {
            ((ViewGroup.MarginLayoutParams) j99Var.getLayoutParams()).rightMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
        }
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(71.0f), getHeight() - 1, (getWidth() - getPaddingRight()) - (kh6.a0 ? bm.M(71.0f) : 0), getHeight() - 1, nwb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mi2 mi2Var = this.e;
        if (mi2Var == null || !mi2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f) + (this.f ? 1 : 0), TLObject.FLAG_30));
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
        ImageView imageView = this.H;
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

    @Override // fwb
    public final void updateColors() {
    }
}

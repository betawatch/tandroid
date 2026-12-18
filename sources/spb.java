// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class spb extends View implements c6c {
    public static Object M;
    public static Vector N;
    public float H;
    public int I;
    public CharSequence J;
    public int K;
    public ValueAnimator L;
    public final y93 a;
    public final TextPaint b;
    public final PorterDuffColorFilter c;
    public StaticLayout d;
    public float e;
    public ym f;
    public final um6 h;
    private final Path n;
    public final ArrayList r;
    public final ArrayList s;
    public boolean w;
    public boolean x;
    public final Object y;

    public spb(Context context, int i, TLObject tLObject, Object obj, boolean z, ArrayList arrayList, y93 y93Var) {
        super(context);
        Vector vector;
        this.K = -12;
        this.a = y93Var;
        setMinimumWidth(cm.M(196.0f));
        setPadding(cm.M(13.0f), cm.M(8.0f), cm.M(13.0f), cm.M(8.0f));
        int i2 = j6c.c6;
        w2a V = j6c.V(j6c.u0(i2, y93Var), 0, 8);
        i7c M2 = m7c.M(i2);
        setBackground(V);
        m7c.j(this, V, null, M2, y93Var);
        setClickable(true);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setTextSize(cm.M(13.0f));
        int i3 = j6c.y8;
        textPaint.setColor(j6c.u0(i3, y93Var));
        this.c = new PorterDuffColorFilter(j6c.u0(i3, y93Var), PorterDuff.Mode.SRC_IN);
        um6 um6Var = new um6(y93Var);
        this.h = um6Var;
        um6Var.setCallback(this);
        um6Var.g(j6c.p1(0.2f, -1), j6c.p1(0.05f, -1));
        Path path = new Path();
        this.n = path;
        um6Var.m(path);
        um6Var.k(4.0f);
        boolean[] zArr = {true};
        this.y = obj;
        if (!z) {
            this.w = true;
            this.x = false;
            ArrayList arrayList2 = new ArrayList();
            this.s = arrayList2;
            arrayList2.addAll(arrayList);
            if (this.s.size() == 1) {
                l47.d0(i).m0((TLRPC.InputStickerSet) this.s.get(0), 0, false, false, new rpb(this, (byte) 0));
                return;
            } else {
                set(this.s.size());
                a(false);
                return;
            }
        }
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = false;
        this.x = false;
        TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = new TLRPC.TL_messages_getAttachedStickers();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            TLRPC.TL_inputStickeredMediaPhoto tL_inputStickeredMediaPhoto = new TLRPC.TL_inputStickeredMediaPhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_inputStickeredMediaPhoto.id = tL_inputPhoto;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            tL_inputPhoto.file_reference = bArr;
            if (bArr == null) {
                tL_inputPhoto.file_reference = new byte[0];
            }
            tL_messages_getAttachedStickers.media = tL_inputStickeredMediaPhoto;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            TLRPC.TL_inputStickeredMediaDocument tL_inputStickeredMediaDocument = new TLRPC.TL_inputStickeredMediaDocument();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputStickeredMediaDocument.id = tL_inputDocument;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            byte[] bArr2 = document.file_reference;
            tL_inputDocument.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument.file_reference = new byte[0];
            }
            tL_messages_getAttachedStickers.media = tL_inputStickeredMediaDocument;
        }
        bw0 bw0Var = new bw0(this, obj, arrayList, zArr, i);
        if (M != obj || (vector = N) == null) {
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getAttachedStickers, new gi(obj, i, (Object) tL_messages_getAttachedStickers, (Object) bw0Var, (byte) 10));
        } else {
            zArr[0] = false;
            bw0Var.run(vector, null);
        }
    }

    private void set(TLRPC.StickerSetCovered stickerSetCovered) {
        CharSequence charSequence;
        SpannableString spannableString = new SpannableString("x " + stickerSetCovered.set.title);
        spannableString.setSpan(new bw4(j6c.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new wqc(cm.o()), 0, spannableString.length(), 33);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null && (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered)) {
            ArrayList<TLRPC.Document> arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i).id == stickerSetCovered.set.thumb_document_id) {
                    document = arrayList.get(i);
                }
            }
            if (document == null && !arrayList.isEmpty()) {
                document = arrayList.get(0);
            }
        }
        if (document != null) {
            spannableString.setSpan(new cn(document, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        setText(cm.J2(this.w ? this.x ? on6.M0(2131744216, null) : on6.M0(2131744221, null) : on6.M0(2131744213, null), charSequence, "%s"));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            this.H = 1.0f;
            invalidate();
            post(new ibb(this, (byte) 21));
        } else {
            this.L = ValueAnimator.ofFloat(this.H, 1.0f);
            this.L.addUpdateListener(new u30((byte) 9, this, this.d == null || Math.abs(getMeasuredHeight() - (getPaddingBottom() + (this.d.getHeight() + getPaddingTop()))) > cm.M(3.0f)));
            this.L.setInterpolator(i83.h);
            this.L.setStartDelay(150L);
            this.L.setDuration(400L);
            this.L.start();
        }
    }

    public final /* synthetic */ void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        set(tL_messages_stickerSet);
        a(false);
    }

    public final void c(TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            M = obj;
            N = vector;
            int i2 = 0;
            while (true) {
                int size = vector.objects.size();
                arrayList2 = this.s;
                arrayList3 = this.r;
                if (i2 >= size) {
                    break;
                }
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i2);
                arrayList3.add(stickerSetCovered);
                TLRPC.StickerSet stickerSet = stickerSetCovered.set;
                if (stickerSet != null) {
                    arrayList2.add(l47.b0(stickerSet));
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    if (stickerSet2.emojis) {
                        this.w = true;
                    } else if (!stickerSet2.masks) {
                        this.x = true;
                    }
                }
                i2++;
            }
            int size2 = (arrayList != null ? arrayList.size() : 0) + (arrayList3 == null ? 0 : arrayList3.size());
            if (arrayList2 != null && arrayList != null && !arrayList.isEmpty()) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) arrayList.get(i3);
                    long j = inputStickerSet.id;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            arrayList2.add(inputStickerSet);
                            break;
                        } else if (((TLRPC.InputStickerSet) arrayList2.get(i4)).id != j) {
                            i4++;
                        }
                    }
                }
                this.w = true;
            }
            if (size2 != 1) {
                set(size2);
            } else if (arrayList3.size() >= 1) {
                set((TLRPC.StickerSetCovered) arrayList3.get(0));
            } else {
                if (arrayList != null && arrayList.size() >= 1) {
                    zArr[0] = false;
                    l47.d0(i).m0((TLRPC.InputStickerSet) arrayList.get(0), 0, false, false, new rpb(this, (byte) 1));
                    return;
                }
                set(0);
            }
            a(zArr[0]);
        }
    }

    public final /* synthetic */ void d(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        set(tL_messages_stickerSet);
        a(true);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f = this.H;
        if (f < 1.0f) {
            um6 um6Var = this.h;
            um6Var.setAlpha((int) ((1.0f - f) * 255.0f));
            this.n.rewind();
            Path path = this.n;
            float paddingLeft = getPaddingLeft();
            float paddingTop = getPaddingTop();
            float measuredWidth = getMeasuredWidth() - getPaddingRight();
            float M2 = cm.M(12.0f) + getPaddingTop();
            Path.Direction direction = Path.Direction.CW;
            path.addRect(paddingLeft, paddingTop, measuredWidth, M2, direction);
            this.n.addRect(getPaddingLeft(), cm.M(16.0f) + getPaddingTop(), (((getMeasuredWidth() - getPaddingRight()) - getPaddingLeft()) * 0.46f) + getPaddingLeft(), cm.M(28.0f) + getPaddingTop(), direction);
            um6Var.draw(canvas);
            invalidate();
        }
        if (this.d != null) {
            if (this.H > 0.0f) {
                canvas.save();
                canvas.translate(getPaddingLeft() - (on6.a0 ? 0.0f : this.e), getPaddingTop());
                this.b.setAlpha((int) (this.H * 255.0f));
                this.d.draw(canvas);
                cn.drawAnimatedEmojis(canvas, this.d, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, this.H, this.c);
                canvas.restore();
            }
        }
    }

    public h44 getAlert() {
        ArrayList arrayList = this.s;
        if (arrayList != null) {
            return new h44(null, getContext(), this.a, arrayList);
        }
        int i = -this.K;
        this.K = i;
        cm.D3(i, this, null);
        uy0.H.a();
        return null;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getMode(i) == 1073741824;
        int paddingTop = getPaddingTop();
        int M2 = cm.M(29.0f);
        StaticLayout staticLayout = this.d;
        setMeasuredDimension(z ? View.MeasureSpec.getSize(i) : getMinimumWidth(), getPaddingBottom() + cm.X1(this.H, M2, staticLayout == null ? cm.M(29.0f) : staticLayout.getHeight()) + paddingTop);
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        if (z) {
            CharSequence charSequence = this.J;
            if (charSequence == null && (this.d == null || this.I == size)) {
                return;
            }
            if (charSequence == null) {
                charSequence = this.d.getText();
            }
            setText(charSequence);
            this.J = null;
            this.I = size;
        }
    }

    public void setText(CharSequence charSequence) {
        if (getMeasuredWidth() <= 0) {
            this.J = charSequence;
            return;
        }
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        if (measuredWidth <= 0) {
            this.J = charSequence;
            return;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, this.b, measuredWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? this.d.getLineLeft(0) : 0.0f;
        if (this.d.getLineCount() > 0) {
            this.d.getLineWidth(0);
        }
        this.f = cn.update(0, this, this.f, this.d);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            TextPaint textPaint = this.b;
            if (textPaint != null) {
                textPaint.setColor(j6c.u0(j6c.y8, this.a));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h || super.verifyDrawable(drawable);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    private void set(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.Document document;
        CharSequence charSequence;
        String M0;
        if (tL_messages_stickerSet == null) {
            return;
        }
        SpannableString spannableString = new SpannableString("x " + tL_messages_stickerSet.set.title);
        spannableString.setSpan(new bw4(j6c.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new wqc(cm.o()), 0, spannableString.length(), 33);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                document = null;
                break;
            } else {
                if (arrayList.get(i).id == tL_messages_stickerSet.set.thumb_document_id) {
                    document = arrayList.get(i);
                    break;
                }
                i++;
            }
        }
        if (document == null && !arrayList.isEmpty()) {
            document = arrayList.get(0);
        }
        if (document != null) {
            spannableString.setSpan(new cn(document, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        if (!this.w) {
            M0 = on6.M0(2131744213, null);
        } else if (this.x) {
            M0 = on6.M0(2131744216, null);
        } else {
            M0 = on6.M0(2131744221, null);
        }
        setText(cm.J2(M0, charSequence, "%s"));
    }

    private void set(int i) {
        boolean z = this.w;
        um6 um6Var = this.h;
        if (!z) {
            setText(cm.Q2(on6.G(i, "StoryContainsStickers", new Object[0]), 0, j6c.u0(j6c.Rc, um6Var.a), null, null));
        } else if (this.x) {
            setText(cm.Q2(on6.G(i, "StoryContainsStickersEmoji", new Object[0]), 0, j6c.u0(j6c.Rc, um6Var.a), null, null));
        } else {
            setText(cm.Q2(on6.G(i, "StoryContainsEmoji", new Object[0]), 0, j6c.u0(j6c.Rc, um6Var.a), null, null));
        }
    }
}

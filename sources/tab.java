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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tab extends View implements tue {
    public static Object M;
    public static Vector N;
    public float H;
    public int I;
    public CharSequence J;
    public int K;
    public ValueAnimator L;
    public final j63 a;
    public final TextPaint b;
    public final PorterDuffColorFilter c;
    public StaticLayout d;
    public float e;
    public ln f;
    public final ge6 h;
    private final Path n;
    public final ArrayList r;
    public final ArrayList s;
    public boolean w;
    public boolean x;
    public final Object y;

    public tab(Context context, int i, TLObject tLObject, Object obj, boolean z, ArrayList arrayList, j63 j63Var) {
        super(context);
        Vector vector;
        this.K = -12;
        this.a = j63Var;
        setMinimumWidth(pm.M(196.0f));
        setPadding(pm.M(13.0f), pm.M(8.0f), pm.M(13.0f), pm.M(8.0f));
        int i2 = ave.c6;
        rq9 W = ave.W(ave.u0(i2, j63Var), 0, 8);
        xve M2 = bwe.M(i2);
        setBackground(W);
        bwe.j(this, W, null, M2, j63Var);
        setClickable(true);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setTextSize(pm.M(13.0f));
        int i3 = ave.y8;
        textPaint.setColor(ave.u0(i3, j63Var));
        this.c = new PorterDuffColorFilter(ave.u0(i3, j63Var), PorterDuff.Mode.SRC_IN);
        ge6 ge6Var = new ge6(j63Var);
        this.h = ge6Var;
        ge6Var.setCallback(this);
        ge6Var.f(ave.q1(0.2f, -1), ave.q1(0.05f, -1));
        Path path = new Path();
        this.n = path;
        ge6Var.l(path);
        ge6Var.j(4.0f);
        boolean[] zArr = {true};
        this.y = obj;
        if (!z) {
            this.w = true;
            this.x = false;
            ArrayList arrayList2 = new ArrayList();
            this.s = arrayList2;
            arrayList2.addAll(arrayList);
            if (this.s.size() == 1) {
                cw6.e0(i).n0((q6c) this.s.get(0), 0, false, false, new sab(this, (byte) 0));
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
        j9e j9eVar = new j9e();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            g7c g7cVar = new g7c();
            x4c x4cVar = new x4c((byte) 0);
            g7cVar.id = x4cVar;
            x4cVar.id = photo.id;
            x4cVar.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            x4cVar.file_reference = bArr;
            if (bArr == null) {
                x4cVar.file_reference = new byte[0];
            }
            j9eVar.media = g7cVar;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            f7c f7cVar = new f7c();
            d1c d1cVar = new d1c((byte) 0);
            f7cVar.id = d1cVar;
            d1cVar.id = document.id;
            d1cVar.access_hash = document.access_hash;
            byte[] bArr2 = document.file_reference;
            d1cVar.file_reference = bArr2;
            if (bArr2 == null) {
                d1cVar.file_reference = new byte[0];
            }
            j9eVar.media = f7cVar;
        }
        kv0 kv0Var = new kv0(this, obj, arrayList, zArr, i);
        if (M != obj || (vector = N) == null) {
            ConnectionsManager.getInstance(i).sendRequest(j9eVar, new xi(obj, i, (Object) j9eVar, (Object) kv0Var, (byte) 10));
        } else {
            zArr[0] = false;
            kv0Var.run(vector, null);
        }
    }

    private void set(szc szcVar) {
        CharSequence charSequence;
        SpannableString spannableString = new SpannableString("x " + szcVar.set.title);
        spannableString.setSpan(new nq4(ave.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new xef(pm.o()), 0, spannableString.length(), 33);
        TLRPC.Document document = szcVar.cover;
        if (document == null && (szcVar instanceof uzc)) {
            ArrayList<TLRPC.Document> arrayList = ((uzc) szcVar).documents;
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i).id == szcVar.set.thumb_document_id) {
                    document = arrayList.get(i);
                }
            }
            if (document == null && !arrayList.isEmpty()) {
                document = arrayList.get(0);
            }
        }
        if (document != null) {
            spannableString.setSpan(new pn(document, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        setText(pm.L2(this.w ? this.x ? rf6.M0(2131744109, null) : rf6.M0(2131744114, null) : rf6.M0(2131744106, null), charSequence, "%s"));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            this.H = 1.0f;
            invalidate();
            post(new jva(this, (byte) 26));
        } else {
            this.L = ValueAnimator.ofFloat(this.H, 1.0f);
            this.L.addUpdateListener(new z30(this, this.d == null || Math.abs(getMeasuredHeight() - (getPaddingBottom() + (this.d.getHeight() + getPaddingTop()))) > pm.M(3.0f), (byte) 9));
            this.L.setInterpolator(t43.h);
            this.L.setStartDelay(150L);
            this.L.setDuration(400L);
            this.L.start();
        }
    }

    public final /* synthetic */ void b(dpd dpdVar) {
        set(dpdVar);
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
                szc szcVar = (szc) vector.objects.get(i2);
                arrayList3.add(szcVar);
                rzc rzcVar = szcVar.set;
                if (rzcVar != null) {
                    arrayList2.add(cw6.c0(rzcVar));
                    rzc rzcVar2 = szcVar.set;
                    if (rzcVar2.emojis) {
                        this.w = true;
                    } else if (!rzcVar2.masks) {
                        this.x = true;
                    }
                }
                i2++;
            }
            int size2 = (arrayList != null ? arrayList.size() : 0) + (arrayList3 == null ? 0 : arrayList3.size());
            if (arrayList2 != null && arrayList != null && !arrayList.isEmpty()) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    q6c q6cVar = (q6c) arrayList.get(i3);
                    long j = q6cVar.id;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            arrayList2.add(q6cVar);
                            break;
                        } else if (((q6c) arrayList2.get(i4)).id != j) {
                            i4++;
                        }
                    }
                }
                this.w = true;
            }
            if (size2 != 1) {
                set(size2);
            } else if (arrayList3.size() >= 1) {
                set((szc) arrayList3.get(0));
            } else {
                if (arrayList != null && arrayList.size() >= 1) {
                    zArr[0] = false;
                    cw6.e0(i).n0((q6c) arrayList.get(0), 0, false, false, new sab(this, (byte) 1));
                    return;
                }
                set(0);
            }
            a(zArr[0]);
        }
    }

    public final /* synthetic */ void d(dpd dpdVar) {
        set(dpdVar);
        a(true);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f = this.H;
        if (f < 1.0f) {
            ge6 ge6Var = this.h;
            ge6Var.setAlpha((int) ((1.0f - f) * 255.0f));
            this.n.rewind();
            Path path = this.n;
            float paddingLeft = getPaddingLeft();
            float paddingTop = getPaddingTop();
            float measuredWidth = getMeasuredWidth() - getPaddingRight();
            float M2 = pm.M(12.0f) + getPaddingTop();
            Path.Direction direction = Path.Direction.CW;
            path.addRect(paddingLeft, paddingTop, measuredWidth, M2, direction);
            this.n.addRect(getPaddingLeft(), pm.M(16.0f) + getPaddingTop(), (((getMeasuredWidth() - getPaddingRight()) - getPaddingLeft()) * 0.46f) + getPaddingLeft(), pm.M(28.0f) + getPaddingTop(), direction);
            ge6Var.draw(canvas);
            invalidate();
        }
        if (this.d != null) {
            if (this.H > 0.0f) {
                canvas.save();
                canvas.translate(getPaddingLeft() - (rf6.a0 ? 0.0f : this.e), getPaddingTop());
                this.b.setAlpha((int) (this.H * 255.0f));
                this.d.draw(canvas);
                pn.drawAnimatedEmojis(canvas, this.d, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, this.H, this.c);
                canvas.restore();
            }
        }
    }

    public l04 getAlert() {
        ArrayList arrayList = this.s;
        if (arrayList != null) {
            return new l04(null, getContext(), this.a, arrayList);
        }
        int i = -this.K;
        this.K = i;
        pm.F3(i, this, null);
        dy0.H.a();
        return null;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getMode(i) == 1073741824;
        int paddingTop = getPaddingTop();
        int M2 = pm.M(29.0f);
        StaticLayout staticLayout = this.d;
        setMeasuredDimension(z ? View.MeasureSpec.getSize(i) : getMinimumWidth(), getPaddingBottom() + pm.Y1(this.H, M2, staticLayout == null ? pm.M(29.0f) : staticLayout.getHeight()) + paddingTop);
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
        this.f = pn.update(0, this, this.f, this.d);
    }

    @Override // tue
    public final void updateColors() {
        try {
            TextPaint textPaint = this.b;
            if (textPaint != null) {
                textPaint.setColor(ave.u0(ave.y8, this.a));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h || super.verifyDrawable(drawable);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    private void set(dpd dpdVar) {
        TLRPC.Document document;
        CharSequence charSequence;
        String M0;
        if (dpdVar == null) {
            return;
        }
        SpannableString spannableString = new SpannableString("x " + dpdVar.set.title);
        spannableString.setSpan(new nq4(ave.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new xef(pm.o()), 0, spannableString.length(), 33);
        ArrayList<TLRPC.Document> arrayList = dpdVar.documents;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                document = null;
                break;
            } else {
                if (arrayList.get(i).id == dpdVar.set.thumb_document_id) {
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
            spannableString.setSpan(new pn(document, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        if (!this.w) {
            M0 = rf6.M0(2131744106, null);
        } else if (this.x) {
            M0 = rf6.M0(2131744109, null);
        } else {
            M0 = rf6.M0(2131744114, null);
        }
        setText(pm.L2(M0, charSequence, "%s"));
    }

    private void set(int i) {
        boolean z = this.w;
        ge6 ge6Var = this.h;
        if (!z) {
            setText(pm.S2(rf6.G(i, "StoryContainsStickers", new Object[0]), 0, ave.u0(ave.Rc, ge6Var.a), null, null));
        } else if (this.x) {
            setText(pm.S2(rf6.G(i, "StoryContainsStickersEmoji", new Object[0]), 0, ave.u0(ave.Rc, ge6Var.a), null, null));
        } else {
            setText(pm.S2(rf6.G(i, "StoryContainsEmoji", new Object[0]), 0, ave.u0(ave.Rc, ge6Var.a), null, null));
        }
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m5b extends View implements xue {
    public static Object M;
    public static Vector N;
    public float H;
    public int I;
    public CharSequence J;
    public int K;
    public ValueAnimator L;
    public final e53 a;
    public final TextPaint b;
    public final PorterDuffColorFilter c;
    public StaticLayout d;
    public float e;
    public ln f;
    public final ec6 h;
    private final Path n;
    public final ArrayList r;
    public final ArrayList s;
    public boolean w;
    public boolean x;
    public final Object y;

    public m5b(Context context, int i, TLObject tLObject, Object obj, boolean z, ArrayList arrayList, e53 e53Var) {
        super(context);
        Vector vector;
        this.K = -12;
        this.a = e53Var;
        setMinimumWidth(pm.M(196.0f));
        setPadding(pm.M(13.0f), pm.M(8.0f), pm.M(13.0f), pm.M(8.0f));
        int i2 = eve.c6;
        km9 W = eve.W(eve.u0(i2, e53Var), 0, 8);
        bwe M2 = fwe.M(i2);
        setBackground(W);
        fwe.j(this, W, null, M2, e53Var);
        setClickable(true);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setTextSize(pm.M(13.0f));
        int i3 = eve.y8;
        textPaint.setColor(eve.u0(i3, e53Var));
        this.c = new PorterDuffColorFilter(eve.u0(i3, e53Var), PorterDuff.Mode.SRC_IN);
        ec6 ec6Var = new ec6(e53Var);
        this.h = ec6Var;
        ec6Var.setCallback(this);
        ec6Var.f(eve.q1(0.2f, -1), eve.q1(0.05f, -1));
        Path path = new Path();
        this.n = path;
        ec6Var.l(path);
        ec6Var.j(4.0f);
        boolean[] zArr = {true};
        this.y = obj;
        if (!z) {
            this.w = true;
            this.x = false;
            ArrayList arrayList2 = new ArrayList();
            this.s = arrayList2;
            arrayList2.addAll(arrayList);
            if (this.s.size() == 1) {
                ut6.e0(i).n0((a5c) this.s.get(0), 0, false, false, new l5b(this, (byte) 0));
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
        o9e o9eVar = new o9e();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            q5c q5cVar = new q5c();
            h3c h3cVar = new h3c((byte) 0);
            q5cVar.id = h3cVar;
            h3cVar.id = photo.id;
            h3cVar.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            h3cVar.file_reference = bArr;
            if (bArr == null) {
                h3cVar.file_reference = new byte[0];
            }
            o9eVar.media = q5cVar;
        } else if (tLObject instanceof dsb) {
            dsb dsbVar = (dsb) tLObject;
            p5c p5cVar = new p5c();
            izb izbVar = new izb((byte) 0);
            p5cVar.id = izbVar;
            izbVar.id = dsbVar.id;
            izbVar.access_hash = dsbVar.access_hash;
            byte[] bArr2 = dsbVar.file_reference;
            izbVar.file_reference = bArr2;
            if (bArr2 == null) {
                izbVar.file_reference = new byte[0];
            }
            o9eVar.media = p5cVar;
        }
        gv0 gv0Var = new gv0(this, obj, arrayList, zArr, i);
        if (M != obj || (vector = N) == null) {
            ConnectionsManager.getInstance(i).sendRequest(o9eVar, new wi(obj, i, (Object) o9eVar, (Object) gv0Var, (byte) 10));
        } else {
            zArr[0] = false;
            gv0Var.run(vector, null);
        }
    }

    private void set(vzc vzcVar) {
        CharSequence charSequence;
        SpannableString spannableString = new SpannableString("x " + vzcVar.set.title);
        spannableString.setSpan(new to4(eve.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new wef(pm.o()), 0, spannableString.length(), 33);
        dsb dsbVar = vzcVar.cover;
        if (dsbVar == null && (vzcVar instanceof xzc)) {
            ArrayList<dsb> arrayList = ((xzc) vzcVar).documents;
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i).id == vzcVar.set.thumb_document_id) {
                    dsbVar = arrayList.get(i);
                }
            }
            if (dsbVar == null && !arrayList.isEmpty()) {
                dsbVar = arrayList.get(0);
            }
        }
        if (dsbVar != null) {
            spannableString.setSpan(new pn(dsbVar, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        setText(pm.L2(this.w ? this.x ? md6.M0(2131744074, null) : md6.M0(2131744079, null) : md6.M0(2131744071, null), charSequence, "%s"));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            this.H = 1.0f;
            invalidate();
            post(new kqa(this, (byte) 25));
        } else {
            this.L = ValueAnimator.ofFloat(this.H, 1.0f);
            this.L.addUpdateListener(new y30(this, this.d == null || Math.abs(getMeasuredHeight() - (getPaddingBottom() + (this.d.getHeight() + getPaddingTop()))) > pm.M(3.0f), (byte) 9));
            this.L.setInterpolator(q33.h);
            this.L.setStartDelay(150L);
            this.L.setDuration(400L);
            this.L.start();
        }
    }

    public final /* synthetic */ void b(jpd jpdVar) {
        set(jpdVar);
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
                vzc vzcVar = (vzc) vector.objects.get(i2);
                arrayList3.add(vzcVar);
                uzc uzcVar = vzcVar.set;
                if (uzcVar != null) {
                    arrayList2.add(ut6.c0(uzcVar));
                    uzc uzcVar2 = vzcVar.set;
                    if (uzcVar2.emojis) {
                        this.w = true;
                    } else if (!uzcVar2.masks) {
                        this.x = true;
                    }
                }
                i2++;
            }
            int size2 = (arrayList != null ? arrayList.size() : 0) + (arrayList3 == null ? 0 : arrayList3.size());
            if (arrayList2 != null && arrayList != null && !arrayList.isEmpty()) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    a5c a5cVar = (a5c) arrayList.get(i3);
                    long j = a5cVar.id;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            arrayList2.add(a5cVar);
                            break;
                        } else if (((a5c) arrayList2.get(i4)).id != j) {
                            i4++;
                        }
                    }
                }
                this.w = true;
            }
            if (size2 != 1) {
                set(size2);
            } else if (arrayList3.size() >= 1) {
                set((vzc) arrayList3.get(0));
            } else {
                if (arrayList != null && arrayList.size() >= 1) {
                    zArr[0] = false;
                    ut6.e0(i).n0((a5c) arrayList.get(0), 0, false, false, new l5b(this, (byte) 1));
                    return;
                }
                set(0);
            }
            a(zArr[0]);
        }
    }

    public final /* synthetic */ void d(jpd jpdVar) {
        set(jpdVar);
        a(true);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f = this.H;
        if (f < 1.0f) {
            ec6 ec6Var = this.h;
            ec6Var.setAlpha((int) ((1.0f - f) * 255.0f));
            this.n.rewind();
            Path path = this.n;
            float paddingLeft = getPaddingLeft();
            float paddingTop = getPaddingTop();
            float measuredWidth = getMeasuredWidth() - getPaddingRight();
            float M2 = pm.M(12.0f) + getPaddingTop();
            Path.Direction direction = Path.Direction.CW;
            path.addRect(paddingLeft, paddingTop, measuredWidth, M2, direction);
            this.n.addRect(getPaddingLeft(), pm.M(16.0f) + getPaddingTop(), (((getMeasuredWidth() - getPaddingRight()) - getPaddingLeft()) * 0.46f) + getPaddingLeft(), pm.M(28.0f) + getPaddingTop(), direction);
            ec6Var.draw(canvas);
            invalidate();
        }
        if (this.d != null) {
            if (this.H > 0.0f) {
                canvas.save();
                canvas.translate(getPaddingLeft() - (md6.a0 ? 0.0f : this.e), getPaddingTop());
                this.b.setAlpha((int) (this.H * 255.0f));
                this.d.draw(canvas);
                pn.drawAnimatedEmojis(canvas, this.d, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, this.H, this.c);
                canvas.restore();
            }
        }
    }

    public wy3 getAlert() {
        ArrayList arrayList = this.s;
        if (arrayList != null) {
            return new wy3(null, getContext(), this.a, arrayList);
        }
        int i = -this.K;
        this.K = i;
        pm.F3(i, this, null);
        yx0.H.a();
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

    @Override // xue
    public final void updateColors() {
        try {
            TextPaint textPaint = this.b;
            if (textPaint != null) {
                textPaint.setColor(eve.u0(eve.y8, this.a));
                invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h || super.verifyDrawable(drawable);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    private void set(jpd jpdVar) {
        dsb dsbVar;
        CharSequence charSequence;
        String M0;
        if (jpdVar == null) {
            return;
        }
        SpannableString spannableString = new SpannableString("x " + jpdVar.set.title);
        spannableString.setSpan(new to4(eve.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new wef(pm.o()), 0, spannableString.length(), 33);
        ArrayList<dsb> arrayList = jpdVar.documents;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                dsbVar = null;
                break;
            } else {
                if (arrayList.get(i).id == jpdVar.set.thumb_document_id) {
                    dsbVar = arrayList.get(i);
                    break;
                }
                i++;
            }
        }
        if (dsbVar == null && !arrayList.isEmpty()) {
            dsbVar = arrayList.get(0);
        }
        if (dsbVar != null) {
            spannableString.setSpan(new pn(dsbVar, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        if (!this.w) {
            M0 = md6.M0(2131744071, null);
        } else if (this.x) {
            M0 = md6.M0(2131744074, null);
        } else {
            M0 = md6.M0(2131744079, null);
        }
        setText(pm.L2(M0, charSequence, "%s"));
    }

    private void set(int i) {
        boolean z = this.w;
        ec6 ec6Var = this.h;
        if (!z) {
            setText(pm.S2(md6.G(i, "StoryContainsStickers", new Object[0]), 0, eve.u0(eve.Rc, ec6Var.a), null, null));
        } else if (this.x) {
            setText(pm.S2(md6.G(i, "StoryContainsStickersEmoji", new Object[0]), 0, eve.u0(eve.Rc, ec6Var.a), null, null));
        } else {
            setText(pm.S2(md6.G(i, "StoryContainsEmoji", new Object[0]), 0, eve.u0(eve.Rc, ec6Var.a), null, null));
        }
    }
}

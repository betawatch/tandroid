// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class iod extends tod {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override // tod
    public final boolean B() {
        ood oodVar;
        n1a n1aVar;
        CharSequence q;
        String str;
        if (!this.u0 || (oodVar = this.W) == null || ((vf2) oodVar).getMessageObject() == null || (n1aVar = ((vf2) this.W).getMessageObject().z2) == null || n1aVar.n.isEmpty() || (q = q()) == null || q.length() == 0) {
            return false;
        }
        try {
            str = n1aVar.v(this.u, this.v);
        } catch (Exception e) {
            lk4.g(e, true);
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        an.f(q, str);
        return true;
    }

    @Override // tod
    public final void D(boolean z) {
        ood oodVar = this.W;
        if (oodVar == null || !((vf2) oodVar).L2() || z) {
            return;
        }
        vf2 vf2Var = (vf2) this.W;
        int i1 = vf2Var.getMessageObject().i1();
        SparseArray sparseArray = this.p0;
        Animator animator = (Animator) sparseArray.get(i1);
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        vf2Var.setSelectedBackgroundProgress(0.01f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
        ofFloat.addUpdateListener(new tz0(vf2Var, i1, (byte) 4));
        ofFloat.addListener(new hf2(vf2Var, (byte) 1));
        ofFloat.setDuration(300L);
        ofFloat.start();
        sparseArray.put(i1, ofFloat);
    }

    @Override // tod
    public final void K(ood oodVar, ood oodVar2) {
        vf2 vf2Var = (vf2) oodVar;
        vf2 vf2Var2 = (vf2) oodVar2;
        boolean z = vf2Var2 == null || !(vf2Var2.getMessageObject() == null || vf2Var2.getMessageObject().i1() == vf2Var.getMessageObject().i1());
        this.w = vf2Var.getMessageObject().i1();
        try {
            int i = vf2Var.getMessageObject().k.edit_date;
        } catch (Exception unused) {
        }
        this.U = 0.0f;
        this.q0 = this.r0;
        this.s0 = this.t0;
        this.u0 = this.v0;
        int i2 = this.w;
        SparseArray sparseArray = this.p0;
        Animator animator = (Animator) sparseArray.get(i2);
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new t40((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            vf2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = pwa.a;
        SharedPreferences.Editor edit = wp7.g1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(hh7 hh7Var) {
        try {
            int i = hh7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == hh7Var.i1()) {
            e(true);
        }
    }

    public final void W(hh7 hh7Var, eh7 eh7Var, Canvas canvas) {
        hh7 messageObject;
        ood oodVar = this.W;
        if (oodVar == null || ((vf2) oodVar).getMessageObject() == null || this.q0 || this.s0 || this.u0 || (messageObject = ((vf2) this.W).getMessageObject()) == null || messageObject.C2 == null || hh7Var.i1() != this.w) {
            return;
        }
        int i = this.u;
        int i2 = eh7Var.n;
        int i3 = this.v - i2;
        int i4 = 0;
        int j = Utilities.j(i - i2, eh7Var.e.getText().length(), 0);
        int j2 = Utilities.j(i3, eh7Var.e.getText().length(), 0);
        if (j != j2) {
            boolean a4 = messageObject.a4();
            Paint paint = this.p;
            Paint paint2 = this.o;
            if (a4) {
                int i5 = fqd.Gc;
                paint2.setColor(s(i5));
                paint.setColor(s(i5));
            } else {
                int i6 = fqd.fg;
                paint2.setColor(s(i6));
                paint.setColor(s(i6));
            }
            if (eh7Var.M) {
                i4 = an.M(10.0f);
            } else if (eh7Var.L) {
                i4 = an.M(0.0f);
            }
            g(canvas, eh7Var.e, j, j2, true, true, i4);
        }
    }

    public final void X(boolean z, StaticLayout staticLayout, Canvas canvas) {
        if (this.q0) {
            Paint paint = this.p;
            Paint paint2 = this.o;
            if (z) {
                int i = fqd.Gc;
                paint2.setColor(s(i));
                paint.setColor(s(i));
            } else {
                int i2 = fqd.fg;
                paint2.setColor(s(i2));
                paint.setColor(s(i2));
            }
            g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
        }
    }

    public final void Y(hh7 hh7Var, n1a n1aVar, Canvas canvas) {
        iod iodVar;
        Canvas canvas2;
        if (!this.u0 || n1aVar == null) {
            return;
        }
        ArrayList arrayList = n1aVar.n;
        ood oodVar = this.W;
        if (oodVar == null || ((vf2) oodVar).getMessageObject() == null || ((vf2) this.W).getMessageObject().i1() != hh7Var.i1()) {
            return;
        }
        boolean a4 = hh7Var.a4();
        Paint paint = this.p;
        Paint paint2 = this.o;
        if (a4) {
            int i = fqd.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = fqd.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            Layout a = ((rod) arrayList.get(i3)).a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) n1aVar.o.get(i3)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(this.u - intValue, length, 0);
                int j2 = Utilities.j(this.v - intValue, length, 0);
                if (j != j2) {
                    boolean z = this.u >= intValue;
                    boolean z2 = this.v <= intValue + length;
                    canvas.save();
                    canvas.translate(r2.getX(), r2.getY());
                    iodVar = this;
                    canvas2 = canvas;
                    iodVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                    canvas2.restore();
                    i3++;
                    this = iodVar;
                    canvas = canvas2;
                }
            }
            iodVar = this;
            canvas2 = canvas;
            i3++;
            this = iodVar;
            canvas = canvas2;
        }
    }

    public final void Z(vf2 vf2Var, int i, int i2) {
        if (vf2Var == null) {
            return;
        }
        this.W = vf2Var;
        this.w = vf2Var.getMessageObject().i1();
        boolean z = ((vf2) this.W).getMessageObject().D == 36 && ((vf2) this.W).getMessageObject().z2 != null;
        this.u0 = z;
        if (z) {
            this.q0 = false;
            this.s0 = false;
        }
        this.u = i;
        this.v = i2;
        v();
        r7h r7hVar = this.D;
        if (r7hVar != null) {
            r7hVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        sod sodVar = this.C;
        if (sodVar != null) {
            sodVar.setVisibility(0);
        }
        S();
    }

    public final void a0(vf2 vf2Var) {
        ArrayList arrayList;
        n1a n1aVar;
        this.X = vf2Var;
        hh7 messageObject = vf2Var.getMessageObject();
        cg2 cg2Var = vf2Var.Hb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && vf2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, vf2Var.getDescriptionlayout().getWidth() + i, vf2Var.getDescriptionlayout().getHeight() + this.d);
            return;
        }
        if (this.t0 && vf2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, vf2Var.getFactCheckLayout().getWidth() + i2, vf2Var.getFactCheckLayout().getHeight() + this.d);
            return;
        }
        if (this.v0 && messageObject != null && (n1aVar = messageObject.z2) != null && !n1aVar.n.isEmpty()) {
            n1a n1aVar2 = messageObject.z2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, n1aVar2.C + i3, n1aVar2.t() + i4);
            return;
        }
        if (vf2Var.m2() && vf2Var.getCaptionLayout().f.size() > 0) {
            eh7 eh7Var = (eh7) w50.g(1, vf2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, eh7Var.e.getWidth() + i5, (int) (eh7Var.r(vf2Var.getCaptionLayout().f, cg2Var) + this.d + eh7Var.f + eh7Var.e.getHeight()));
        } else {
            if (messageObject == null || (arrayList = messageObject.C2) == null || arrayList.size() <= 0) {
                this.X = null;
                return;
            }
            eh7 eh7Var2 = (eh7) w50.g(1, messageObject.C2);
            int i6 = this.c;
            rect.set(i6, this.d, eh7Var2.e.getWidth() + i6, (int) (eh7Var2.r(messageObject.C2, cg2Var) + this.d + eh7Var2.f + eh7Var2.e.getHeight()));
        }
    }

    public final void b0(int i, int i2) {
        if (this.a == i && this.b == i2) {
            return;
        }
        this.a = i;
        this.b = i2;
        v();
    }

    @Override // tod
    public final void e(boolean z) {
        super.e(z);
        this.q0 = false;
        this.s0 = false;
        this.u0 = false;
    }

    @Override // tod
    public final void h(int i, kn2 kn2Var, boolean z) {
        vf2 vf2Var = (vf2) (z ? this.X : this.W);
        if (vf2Var == null) {
            kn2Var.d = null;
            return;
        }
        hh7 messageObject = vf2Var.getMessageObject();
        if (this.q0) {
            kn2Var.d = vf2Var.getDescriptionlayout();
            kn2Var.b = 0.0f;
            kn2Var.c = 0.0f;
            kn2Var.a = 0;
            return;
        }
        if (this.s0) {
            kn2Var.d = vf2Var.getFactCheckLayout();
            kn2Var.b = 0.0f;
            kn2Var.c = 0.0f;
            kn2Var.a = 0;
            return;
        }
        if (this.u0) {
            n1a n1aVar = messageObject != null ? messageObject.z2 : null;
            if (n1aVar != null) {
                ArrayList arrayList = n1aVar.o;
                ArrayList arrayList2 = n1aVar.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (r4 >= arrayList2.size()) {
                            r4 = -1;
                            break;
                        }
                        int intValue = ((Integer) arrayList.get(r4)).intValue();
                        int length = ((rod) arrayList2.get(r4)).a().getText().length();
                        if (i >= intValue && i <= intValue + length) {
                            break;
                        } else {
                            r4++;
                        }
                    }
                    if (r4 < 0) {
                        r4 = arrayList2.size() - 1;
                    }
                    kn2Var.d = ((rod) arrayList2.get(r4)).a();
                    kn2Var.b = r9.getY();
                    kn2Var.c = r9.getX();
                    kn2Var.a = ((Integer) arrayList.get(r4)).intValue();
                    return;
                }
            }
            kn2Var.d = null;
            return;
        }
        if (vf2Var.m2()) {
            ArrayList arrayList3 = vf2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                kn2Var.d = ((eh7) arrayList3.get(0)).e;
                kn2Var.b = r10.f;
                eh7 eh7Var = (eh7) arrayList3.get(0);
                float f = -(eh7Var.n() ? ((int) Math.ceil(r9.e)) - (eh7Var.M ? an.M(10.0f) : 0) : 0);
                kn2Var.c = f;
                if (eh7Var.L && !eh7Var.M) {
                    kn2Var.c = f + (eh7Var.Y ? an.M(14.0f) : an.M(8.0f));
                }
                kn2Var.a = 0;
                return;
            }
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                eh7 eh7Var2 = (eh7) arrayList3.get(i2);
                int i3 = i - eh7Var2.n;
                if (i3 >= 0 && i3 <= eh7Var2.e.getText().length()) {
                    kn2Var.d = eh7Var2.e;
                    kn2Var.b = eh7Var2.q(arrayList3) + eh7Var2.f;
                    float f2 = -(eh7Var2.n() ? ((int) Math.ceil(r9.e)) - (eh7Var2.M ? an.M(10.0f) : 0) : 0);
                    kn2Var.c = f2;
                    if (eh7Var2.L && !eh7Var2.M) {
                        kn2Var.c = f2 + (eh7Var2.Y ? an.M(14.0f) : an.M(8.0f));
                    }
                    kn2Var.a = eh7Var2.n;
                    return;
                }
            }
            kn2Var.d = null;
            return;
        }
        ArrayList arrayList4 = messageObject.C2;
        if (arrayList4 == null) {
            kn2Var.d = null;
            return;
        }
        if (arrayList4.size() == 1) {
            kn2Var.d = ((eh7) messageObject.C2.get(0)).e;
            kn2Var.b = r9.f;
            eh7 eh7Var3 = (eh7) messageObject.C2.get(0);
            float f3 = -(eh7Var3.n() ? ((int) Math.ceil(messageObject.y2)) - (eh7Var3.M ? an.M(10.0f) : 0) : 0);
            kn2Var.c = f3;
            if (eh7Var3.L && !eh7Var3.M) {
                kn2Var.c = f3 + (eh7Var3.Y ? an.M(14.0f) : an.M(8.0f));
            }
            kn2Var.a = 0;
            return;
        }
        for (int i4 = 0; i4 < messageObject.C2.size(); i4++) {
            eh7 eh7Var4 = (eh7) messageObject.C2.get(i4);
            int i5 = i - eh7Var4.n;
            if (i5 >= 0 && i5 <= eh7Var4.e.getText().length()) {
                kn2Var.d = eh7Var4.e;
                kn2Var.b = eh7Var4.q(messageObject.C2) + eh7Var4.f;
                float f4 = -(eh7Var4.n() ? ((int) Math.ceil(messageObject.y2)) - (eh7Var4.M ? an.M(10.0f) : 0) : 0);
                kn2Var.c = f4;
                if (eh7Var4.L && !eh7Var4.M) {
                    kn2Var.c = f4 + (eh7Var4.Y ? an.M(14.0f) : an.M(8.0f));
                }
                kn2Var.a = eh7Var4.n;
                return;
            }
        }
        kn2Var.d = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02f0, code lost:
    
        r2 = an.M(14.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02fb, code lost:
    
        r7.c = r0 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02f6, code lost:
    
        r2 = an.M(8.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02fe, code lost:
    
        r7.a = r1.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02df, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02c7, code lost:
    
        if (r1.L == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02c9, code lost:
    
        r0 = an.M(0.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02ce, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0303, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x010c, code lost:
    
        if (r6 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x010e, code lost:
    
        r0 = r6.z2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0112, code lost:
    
        if (r0 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0114, code lost:
    
        r1 = r0.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x011a, code lost:
    
        if (r1.isEmpty() != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x011c, code lost:
    
        r6 = org.telegram.tgnet.TLObject.FLAG_31;
        r8 = 0;
        r9 = -1;
        r12 = -1;
        r13 = org.telegram.tgnet.ConnectionsManager.DEFAULT_DATACENTER_ID;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0128, code lost:
    
        if (r8 >= r1.size()) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x012a, code lost:
    
        r14 = (rod) r1.get(r8);
        r15 = r14.getY();
        r2 = r14.a().getHeight() + r15;
        r5 = r14.getX();
        r10 = r14.a().getWidth() + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x014c, code lost:
    
        if (r4 < r15) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x014e, code lost:
    
        if (r4 >= r2) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0150, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0153, code lost:
    
        if (r3 < r5) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0155, code lost:
    
        if (r3 >= r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0157, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x015a, code lost:
    
        r14.a().getText();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0161, code lost:
    
        if (r2 == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0163, code lost:
    
        if (r5 > r3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0165, code lost:
    
        if (r5 <= r6) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0167, code lost:
    
        r6 = r5;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0169, code lost:
    
        if (r15 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x016b, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x017d, code lost:
    
        if (r2 >= r13) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x017f, code lost:
    
        r13 = r2;
        r12 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0181, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x016d, code lost:
    
        r2 = java.lang.Math.min(java.lang.Math.abs(r3 - r5), java.lang.Math.abs(r3 - r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0159, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0152, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0184, code lost:
    
        r19 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0186, code lost:
    
        if (r9 >= 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0188, code lost:
    
        r9 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0189, code lost:
    
        if (r9 >= 0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x018b, code lost:
    
        r2 = 0;
        r5 = org.telegram.tgnet.ConnectionsManager.DEFAULT_DATACENTER_ID;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0194, code lost:
    
        if (r2 >= r1.size()) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0196, code lost:
    
        r6 = (rod) r1.get(r2);
        r8 = r6.getY();
        r6 = java.lang.Math.min(java.lang.Math.abs(r4 - r8), java.lang.Math.abs(r4 - (r6.a().getHeight() + r8)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01b9, code lost:
    
        if (r6 >= r5) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01bb, code lost:
    
        r9 = r2;
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01bd, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01c0, code lost:
    
        r7.d = ((rod) r1.get(r9)).a();
        r7.b = r1.getY();
        r7.c = r1.getX();
        r7.a = ((java.lang.Integer) r0.o.get(r9)).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01ea, code lost:
    
        r19 = -1;
        r7.d = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0111, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x010a, code lost:
    
        if (r18.u0 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e0, code lost:
    
        if (r18.v0 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x01f0, code lost:
    
        r19 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x01fc, code lost:
    
        if (r1.m2() == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x01fe, code lost:
    
        r0 = r1.getCaptionLayout();
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0203, code lost:
    
        r6 = r0.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0209, code lost:
    
        if (r1 >= r6.size()) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x020b, code lost:
    
        r9 = (eh7) r6.get(r1);
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0218, code lost:
    
        if (r11 < r9.q(r6)) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x022a, code lost:
    
        if (r11 > ((r9.q(r6) + r9.f) + r9.l(r5))) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x022c, code lost:
    
        r7.d = r9.e;
        r7.b = r9.q(r6) + r9.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x023c, code lost:
    
        if (r9.M == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x023e, code lost:
    
        r1 = an.M(10.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0248, code lost:
    
        if (r9.n() == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x024a, code lost:
    
        r0 = ((int) java.lang.Math.ceil(r0.e)) - r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0255, code lost:
    
        r0 = -r0;
        r7.c = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x025b, code lost:
    
        if (r9.L == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x025f, code lost:
    
        if (r9.M != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0263, code lost:
    
        if (r9.Y == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0265, code lost:
    
        r1 = an.M(14.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0270, code lost:
    
        r7.c = r0 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x026b, code lost:
    
        r1 = an.M(8.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0273, code lost:
    
        r7.a = r9.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0254, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0243, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0279, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x027c, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0283, code lost:
    
        if (r0 >= r6.C2.size()) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0285, code lost:
    
        r1 = (eh7) r6.C2.get(r0);
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0296, code lost:
    
        if (r11 < r1.q(r6.C2)) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02aa, code lost:
    
        if (r11 > ((r1.q(r6.C2) + r1.f) + r1.l(r5))) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02ac, code lost:
    
        r7.d = r1.e;
        r7.b = r1.q(r6.C2) + r1.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02be, code lost:
    
        if (r1.M == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02c0, code lost:
    
        r0 = an.M(10.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02d3, code lost:
    
        if (r1.n() == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02d5, code lost:
    
        r5 = ((int) java.lang.Math.ceil(r6.y2)) - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02e0, code lost:
    
        r0 = -r5;
        r7.c = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02e6, code lost:
    
        if (r1.L == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02ea, code lost:
    
        if (r1.M != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02ee, code lost:
    
        if (r1.Y == false) goto L152;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b9  */
    @Override // tod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int j(int i, int i2, int i3, int i4, ood oodVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        Layout layout;
        float q;
        int i5;
        float f;
        float f2;
        Layout layout2;
        int i6;
        vf2 vf2Var = (vf2) oodVar;
        if (vf2Var == null) {
            return 0;
        }
        int i7 = i - i3;
        int i8 = i2 - i4;
        if (z) {
            z2 = this.r0;
            z3 = this.t0;
            z4 = this.v0;
        } else {
            z2 = this.q0;
            z3 = this.s0;
            z4 = this.u0;
        }
        if (z2) {
            layout2 = vf2Var.getDescriptionlayout();
        } else {
            if (!z3) {
                if (z4) {
                    n1a n1aVar = vf2Var.getMessageObject() != null ? vf2Var.getMessageObject().z2 : null;
                    if (n1aVar != null) {
                        ArrayList arrayList = n1aVar.n;
                        if (!arrayList.isEmpty()) {
                            rod rodVar = (rod) w50.g(1, arrayList);
                            layout = rodVar.a();
                            f = rodVar.getY();
                        }
                    }
                    return -1;
                }
                if (vf2Var.m2()) {
                    eh7 eh7Var = (eh7) vf2Var.getCaptionLayout().f.get(vf2Var.getCaptionLayout().f.size() - 1);
                    layout = eh7Var.e;
                    q = eh7Var.q(vf2Var.getCaptionLayout().f);
                    i5 = eh7Var.f;
                } else {
                    eh7 eh7Var2 = (eh7) vf2Var.getMessageObject().C2.get(vf2Var.getMessageObject().C2.size() - 1);
                    layout = eh7Var2.e;
                    q = eh7Var2.q(vf2Var.getMessageObject().C2);
                    i5 = eh7Var2.f;
                }
                f = i5 + q;
                Layout layout3 = layout;
                f2 = f;
                layout2 = layout3;
                if (layout2 != null) {
                    if (i8 < 0) {
                        i8 = 1;
                    }
                    int lineBottom = (int) (f2 + layout2.getLineBottom(layout2.getLineCount() - 1));
                    if (i8 > lineBottom) {
                        i8 = lineBottom - 1;
                    }
                    cg2 cg2Var = vf2Var.Hb;
                    hh7 messageObject = vf2Var.getMessageObject();
                    kn2 kn2Var = this.a0;
                    if (z) {
                        if (!this.r0) {
                            if (!this.t0) {
                            }
                            kn2Var.d = vf2Var.getFactCheckLayout();
                            kn2Var.c = 0.0f;
                            kn2Var.b = 0.0f;
                            kn2Var.a = 0;
                            i6 = -1;
                        }
                        kn2Var.d = vf2Var.getDescriptionlayout();
                        kn2Var.c = 0.0f;
                        kn2Var.b = 0.0f;
                        kn2Var.a = 0;
                        i6 = -1;
                    } else {
                        if (!this.q0) {
                            if (!this.s0) {
                            }
                            kn2Var.d = vf2Var.getFactCheckLayout();
                            kn2Var.c = 0.0f;
                            kn2Var.b = 0.0f;
                            kn2Var.a = 0;
                            i6 = -1;
                        }
                        kn2Var.d = vf2Var.getDescriptionlayout();
                        kn2Var.c = 0.0f;
                        kn2Var.b = 0.0f;
                        kn2Var.a = 0;
                        i6 = -1;
                    }
                    Layout layout4 = (Layout) kn2Var.d;
                    if (layout4 == null) {
                        return i6;
                    }
                    int i9 = (int) (i7 - kn2Var.c);
                    int i10 = 0;
                    while (true) {
                        if (i10 >= layout4.getLineCount()) {
                            i10 = i6;
                            break;
                        }
                        float f3 = i8;
                        if (f3 > kn2Var.b + layout4.getLineTop(i10) && f3 < kn2Var.b + layout4.getLineBottom(i10)) {
                            break;
                        }
                        i10++;
                    }
                    if (i10 >= 0) {
                        return layout4.getOffsetForHorizontal(i10, i9) + kn2Var.a;
                    }
                    return i6;
                }
                return -1;
            }
            layout2 = vf2Var.getFactCheckLayout();
        }
        f2 = 0.0f;
        if (layout2 != null) {
        }
        return -1;
    }

    @Override // tod
    public final int l() {
        Layout layout;
        ood oodVar = this.W;
        if (oodVar != null && ((vf2) oodVar).getMessageObject() != null) {
            hh7 messageObject = ((vf2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((vf2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((vf2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                n1a n1aVar = messageObject != null ? messageObject.z2 : null;
                if (n1aVar != null) {
                    ArrayList arrayList = n1aVar.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((rod) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((vf2) this.W).m2()) {
                layout = ((eh7) ((vf2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.C2;
                if (arrayList2 != null) {
                    layout = ((eh7) arrayList2.get(0)).e;
                }
                layout = null;
            }
            if (layout != null) {
                return layout.getLineBottom(0) - layout.getLineTop(0);
            }
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0016, code lost:
    
        if (r1.v0 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r2.m2() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        return r2.getCaptionLayout().a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        return r2.getMessageObject().v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        r1 = r2.getMessageObject().z2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r1 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        return r1.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0035, code lost:
    
        if (r1.u0 != false) goto L24;
     */
    @Override // tod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence r(ood oodVar, boolean z) {
        vf2 vf2Var = (vf2) oodVar;
        if (vf2Var == null || vf2Var.getMessageObject() == null) {
            return null;
        }
        if (z) {
            if (!this.r0) {
                if (!this.t0) {
                }
                return vf2Var.getFactCheckLayout().getText();
            }
            return vf2Var.getDescriptionlayout().getText();
        }
        if (!this.q0) {
            if (!this.s0) {
            }
            return vf2Var.getFactCheckLayout().getText();
        }
        return vf2Var.getDescriptionlayout().getText();
    }

    @Override // tod
    public void v() {
        super.v();
        ood oodVar = this.W;
        if (oodVar != null && ((vf2) oodVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        ood oodVar2 = this.W;
        if (oodVar2 != null) {
            if (this.s0 || this.t0) {
                ((vf2) oodVar2).z2();
            }
        }
    }
}

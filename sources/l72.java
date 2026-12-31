// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l72 extends qb9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public Object e;
    public Object f;
    public final /* synthetic */ Object h;

    public l72(bia biaVar, Context context) {
        this.c = (byte) 2;
        this.h = biaVar;
        this.e = new ArrayList();
        this.f = new bm6();
        this.d = context;
        E();
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                int i = rc9Var.f;
                if (i == 1 || i == 3) {
                    break;
                }
                break;
            default:
                if (rc9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        jqb jqbVar;
        ArrayList arrayList = (ArrayList) this.e;
        arrayList.clear();
        bm6 bm6Var = (bm6) this.f;
        bm6Var.b();
        bia biaVar = (bia) this.h;
        long j = zhf.h(biaVar.a).n;
        if (biaVar.T1) {
            uha uhaVar = new uha();
            uhaVar.id = Long.MAX_VALUE;
            arrayList.add(uhaVar);
            bm6Var.k(uhaVar.id, uhaVar);
        }
        if (!gg7.w1(biaVar.a).H.isEmpty()) {
            qub qubVar = (qub) gg7.w1(biaVar.a).H.get(0);
            arrayList.add(qubVar);
            bm6Var.k(qubVar.id, qubVar);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = gg7.w1(biaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            qub qubVar2 = (qub) arrayList3.get(i);
            if (qubVar2 instanceof evb) {
                long j2 = qubVar2.id;
                if (j2 != j && !nth.B(j2)) {
                    if (nth.D(qubVar2.id)) {
                        if (qubVar2.folder_id == 1) {
                            arrayList2.add(qubVar2);
                        } else {
                            arrayList.add(qubVar2);
                        }
                        bm6Var.k(qubVar2.id, qubVar2);
                    } else {
                        iqb O0 = gg7.w1(biaVar.a).O0(Long.valueOf(-qubVar2.id));
                        if (O0 != null && !gd2.r0(O0) && ((!O0.gigagroup || gd2.N(O0)) && (!gd2.T(O0) || O0.creator || (((jqbVar = O0.admin_rights) != null && jqbVar.post_messages) || O0.megagroup)))) {
                            if (qubVar2.folder_id == 1) {
                                arrayList2.add(qubVar2);
                            } else {
                                arrayList.add(qubVar2);
                            }
                            bm6Var.k(qubVar2.id, qubVar2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        wu1 wu1Var = biaVar.Z1;
        if (wu1Var != null) {
            int i2 = wu1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((qub) c50.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // vb9
    public final int b() {
        switch (this.c) {
            case 0:
                return ((ArrayList) this.e).size() + 2;
            case 1:
                return ((rw3) this.h).w;
            default:
                int size = ((ArrayList) this.e).size();
                return size != 0 ? size + 1 : size;
        }
    }

    @Override // vb9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 1;
                }
                return i != b() - 1 ? 0 : 2;
            case 1:
                rw3 rw3Var = (rw3) this.h;
                if (i == 0) {
                    return 2;
                }
                if (i == rw3Var.h) {
                    return 1;
                }
                return i == rw3Var.s ? 0 : 3;
            default:
                return i == 0 ? 1 : 0;
        }
    }

    @Override // vb9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((n72) this.h).d0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        byte b = this.c;
        Object obj = this.h;
        Object obj2 = null;
        switch (b) {
            case 0:
                if (rc9Var.f == 0) {
                    x59 x59Var = (x59) rc9Var.a;
                    boolean z = i != b() + (-2);
                    ArrayList arrayList = (ArrayList) this.e;
                    int i2 = i - 1;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        obj2 = arrayList.get(i2);
                    }
                    if (obj2 instanceof b69) {
                        b69 b69Var = (b69) obj2;
                        x59Var.a(b69Var, (String) this.f, z);
                        x59Var.d.a(((n72) obj).Q.contains(Integer.valueOf(b69Var.a)), false);
                        break;
                    }
                }
                break;
            case 1:
                rw3 rw3Var = (rw3) obj;
                int i3 = rc9Var.f;
                View view = rc9Var.a;
                if (i3 == 0) {
                    hse hseVar = (hse) view;
                    if (i == rw3Var.s) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i4 = rw3Var.x;
                        if (i4 == 0) {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131751135, null));
                        } else if (i4 == 1) {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131751134, null));
                        }
                        if (oia.q.length() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) pm.X2(rf6.M0(2131742180, null)));
                        }
                        hseVar.setText(spannableStringBuilder);
                        break;
                    }
                } else if (i3 == 1) {
                    rre rreVar = (rre) view;
                    rreVar.g(-1, ave.k6);
                    if (((Drawable) this.e) == null) {
                        Context context = this.d;
                        this.e = context.getResources().getDrawable(R.drawable.poll_add_circle);
                        this.f = context.getResources().getDrawable(R.drawable.poll_add_plus);
                    }
                    Drawable drawable = (Drawable) this.e;
                    Drawable drawable2 = (Drawable) this.f;
                    int i5 = ave.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    bwe.x(rreVar, drawable, i5, null, mode);
                    bwe.x(rreVar, drawable2, ave.e7, null, mode);
                    rreVar.p(rf6.M0(2131745191, null), new in2(drawable, drawable2), rw3Var.n != -1);
                    rreVar.getImageView().setPadding(0, pm.M(7.0f), 0, 0);
                    break;
                } else if (i3 == 3) {
                    tg5 tg5Var = (tg5) view;
                    Long l = (Long) rw3Var.e.get(i - rw3Var.n);
                    long longValue = l.longValue();
                    if (!nth.D(longValue)) {
                        tg5Var.e(rw3Var.getMessagesController().O0(Long.valueOf(-longValue)), null, null, i != rw3Var.r - 1);
                        break;
                    } else {
                        tg5Var.e(rw3Var.getMessagesController().b2(l), null, null, i != rw3Var.r - 1);
                        break;
                    }
                }
                break;
            default:
                bia biaVar = (bia) obj;
                if (rc9Var.f == 0) {
                    eia eiaVar = (eia) rc9Var.a;
                    ArrayList arrayList2 = (ArrayList) this.e;
                    int i6 = i - 1;
                    qub qubVar = (i6 < 0 || i6 >= arrayList2.size()) ? null : (qub) arrayList2.get(i6);
                    if (qubVar != null) {
                        eiaVar.d((fyb) biaVar.P1.get(qubVar), gg7.w1(biaVar.a).F2(qubVar.id), false);
                        long j = qubVar.id;
                        eiaVar.c(j, biaVar.O1.h(j) >= 0, null);
                        break;
                    }
                }
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View x59Var;
        FrameLayout frameLayout;
        View view;
        byte b = this.c;
        float f = 56.0f;
        Context context = this.d;
        Object obj = this.h;
        switch (b) {
            case 0:
                if (i == 0) {
                    x59Var = new x59(((n72) obj).c, context, false);
                } else if (i != 1) {
                    x59Var = new View(context);
                    x59Var.setTag(-33024);
                } else {
                    x59Var = new View(context);
                    x59Var.setLayoutParams(new dc9(-1, pm.M(56.0f)));
                    x59Var.setTag(-33024);
                }
                return new bb9(x59Var);
            case 1:
                rw3 rw3Var = (rw3) obj;
                if (i == 0) {
                    FrameLayout hseVar = new hse(context);
                    bwe.Z(hseVar, context, R.drawable.greydivider_bottom, ave.V6);
                    frameLayout = hseVar;
                } else if (i != 1) {
                    byte b2 = 2;
                    if (i != 2) {
                        FrameLayout tg5Var = new tg5(context, 0, 0, false);
                        ImageView m = of4.m(context, R.drawable.list_reorder);
                        m.setScaleType(ImageView.ScaleType.CENTER);
                        tg5Var.setTag(R.id.object_tag, m);
                        tg5Var.addView(m, g2i.d(40, -1.0f, (rf6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                        m.setOnTouchListener(new h8(this, tg5Var, b2));
                        bwe.s(m, ave.V8, null, PorterDuff.Mode.MULTIPLY);
                        frameLayout = tg5Var;
                    } else {
                        qw3 qw3Var = new qw3(rw3Var, context);
                        rw3Var.f = qw3Var;
                        frameLayout = qw3Var;
                    }
                } else {
                    FrameLayout rreVar = new rre(context);
                    bwe.h(ave.X5, null, rreVar);
                    frameLayout = rreVar;
                }
                return new bb9(frameLayout);
            default:
                bia biaVar = (bia) obj;
                if (i != 0) {
                    view = new View(context);
                    if (biaVar.b2 && biaVar.i2[1] != null) {
                        f = 109.0f;
                    }
                    view.setLayoutParams(new dc9(-1, pm.M(f)));
                } else {
                    tha thaVar = new tha(this, context, biaVar.K0);
                    thaVar.setLayoutParams(new dc9(-1, pm.M(100.0f)));
                    view = thaVar;
                }
                return new bb9(view);
        }
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        switch (this.c) {
            case 1:
                int i = rc9Var.f;
                if (i == 3 || i == 1) {
                    bwe.h(ave.X5, null, rc9Var.a);
                    break;
                }
                break;
        }
    }

    public l72(rw3 rw3Var, Context context) {
        this.c = (byte) 1;
        this.h = rw3Var;
        this.d = context;
    }

    public l72(n72 n72Var, Context context) {
        this.c = (byte) 0;
        this.h = n72Var;
        this.e = new ArrayList();
        this.d = context;
    }
}

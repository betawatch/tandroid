// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oaa extends ma {
    public final wie d;
    public final Context e;
    public kf9 f;
    public ArrayList n;
    public boolean s;
    public id5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public oaa(wie wieVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = wieVar;
        mo9 mo9Var = new mo9(this, (byte) 5);
        xl7 b0 = xl7.b0(b6f.w0);
        b0.a.b(new j20(b0, mo9Var, (byte) 11));
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(tub tubVar) {
        Integer num;
        int i;
        vub P0 = gj7.w1(b6f.w0).P0(tubVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(tubVar.id))) == null) ? tubVar.participants_count : num.intValue();
    }

    public final void G() {
        ArrayList arrayList = this.n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        g(this.n.size() - 1);
    }

    @Override // of9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // of9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((naa) arrayList.get(i)).a;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        naa naaVar = (naa) arrayList.get(i);
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            hba hbaVar = (hba) view;
            naaVar.getClass();
            qzc qzcVar = naaVar.c;
            if (qzcVar != null) {
                hbaVar.setUser(qzcVar);
                String str = naaVar.g;
                if (str != null) {
                    hbaVar.setSubtitle(str);
                    cke.W(hbaVar.e, aje.l5, this.d);
                }
            } else {
                p5c p5cVar = naaVar.d;
                if (p5cVar != null) {
                    if (p5cVar instanceof y5c) {
                        hbaVar.setUser(b6f.h(b6f.w0).f());
                    } else if (p5cVar instanceof z5c) {
                        hbaVar.setUser(gj7.w1(b6f.w0).b2(Long.valueOf(p5cVar.user_id)));
                    } else if (p5cVar instanceof v5c) {
                        tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(p5cVar.chat_id));
                        hbaVar.h(F(O0), O0);
                    } else if (p5cVar instanceof r5c) {
                        tub O02 = gj7.w1(b6f.w0).O0(Long.valueOf(p5cVar.channel_id));
                        hbaVar.h(F(O02), O02);
                    }
                }
            }
            hbaVar.c(naaVar.j, false);
            hbaVar.i(false, 1.0f);
            int i5 = i + 1;
            hbaVar.setDivider(i5 >= this.n.size() || ((naa) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((naa) this.n.get(i5)).a == 7) {
                hbaVar.setDivider(false);
            }
            hbaVar.setOptions(naaVar.m);
            q6f q6fVar = naaVar.n;
            q6f q6fVar2 = naaVar.o;
            ImageView imageView = hbaVar.J;
            ImageView imageView2 = hbaVar.H;
            boolean z2 = q6fVar != null;
            hbaVar.y = z2;
            imageView2.setVisibility((z2 && hbaVar.K) ? 0 : 8);
            imageView2.setOnClickListener(q6fVar);
            z = q6fVar2 != null;
            hbaVar.I = z;
            if (z && hbaVar.K) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(q6fVar2);
            hbaVar.g(this.H, false);
            return;
        }
        if (i3 == 6) {
            yaa yaaVar = (yaa) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((naa) this.n.get(i2)).a != 7;
            yaaVar.w = naaVar.e;
            yaaVar.f();
            yaaVar.setDivider(z);
            yaaVar.c(naaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = naaVar.k;
            if (i6 < 0) {
                i6 = (int) (nm.q.y * 0.3f);
            }
            view.setLayoutParams(new wf9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((aba) view).setLetter(naaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((zab) view).b.getImageReceiver().u0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                tfe tfeVar = (tfe) view;
                tfeVar.g(aje.p6, aje.o6);
                tfeVar.o(naaVar.i, naaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == naaVar.p) {
                        return;
                    }
                    nm.F2(naaVar.p);
                    frameLayout.addView(naaVar.p, nqh.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        id5 id5Var = (id5) view;
        if (TextUtils.equals(id5Var.getText(), naaVar.f)) {
            String str2 = naaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            id5Var.a(str2, naaVar.l);
        } else {
            id5Var.setText(nz3.q(naaVar.f, id5Var.getTextView(), null));
            if (!TextUtils.isEmpty(naaVar.g)) {
                String str3 = naaVar.g;
                lde ldeVar = naaVar.l;
                ck ckVar = id5Var.b;
                ckVar.c(str3, false, true);
                ckVar.setOnClickListener(ldeVar);
                ckVar.setVisibility(0);
            }
        }
        this.w = id5Var;
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View id5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new hba(this.e, this.x, this.y, this.d, this.s);
        } else {
            wie wieVar = this.d;
            if (i == 5) {
                zab zabVar = new zab(context, null, 1, wieVar);
                zabVar.d.setText(ki6.M0(2131747736, null));
                zabVar.e.setText(ki6.M0(2131745369, null));
                zabVar.a.setTranslationY(nm.M(24.0f));
                view = zabVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    id5Var = new aba(context, wieVar);
                    id5Var.setTag(-33024);
                    if (z) {
                        id5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    id5Var = new yaa(context, wieVar);
                    id5Var.setTag(-33024);
                    if (z) {
                        id5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    id5Var = new id5(context, wieVar);
                    id5Var.setTag(-33024);
                    if (z) {
                        id5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    tfe tfeVar = new tfe(context, wieVar);
                    tfeVar.n = (byte) 16;
                    tfeVar.y = 19;
                    view = tfeVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = id5Var;
            }
        }
        return new ue9(view);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof hba) {
            ((hba) view).g(this.H, false);
        }
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class kw2 extends gc9 {
    public ArrayList E;
    public final boolean F;
    public byte G;
    public final boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float N;
    public final Context s;
    public final int w;
    public final boolean x;
    public final zl6 y;
    public final int r = xgc.t0;
    public float M = 1.0f;
    public final ArrayList O = new ArrayList();

    public kw2(Context context, int i, boolean z, zl6 zl6Var, int i2) {
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = zl6Var;
        this.F = i2 != 0;
        this.H = i2 == 2;
    }

    @Override // tb9
    public final String F(int i) {
        if (this.G == 2 || this.J) {
            return null;
        }
        int i2 = this.w;
        int i3 = this.r;
        ArrayList arrayList = i2 == 2 ? ix2.r(i3).k0 : ix2.r(i3).i0;
        int S = S(i);
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        if (i2 == 0 || this.F) {
            if (S <= 0 || S > arrayList.size()) {
                return null;
            }
            return (String) arrayList.get(S - 1);
        }
        if (S < 0 || S >= arrayList.size()) {
            return null;
        }
        return (String) arrayList.get(S);
    }

    @Override // tb9
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // gc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int M(int i) {
        HashMap hashMap;
        ArrayList arrayList;
        boolean z = this.L;
        int i2 = this.r;
        if (z) {
            if (i == 0) {
                return 1;
            }
            if (i == 1) {
                return ix2.r(i2).b0.size() + 2;
            }
            return 0;
        }
        int i3 = this.w;
        ix2 r = ix2.r(i2);
        if (i3 == 2) {
            hashMap = r.j0;
            arrayList = ix2.r(i2).k0;
        } else {
            hashMap = r.h0;
            arrayList = ix2.r(i2).i0;
        }
        boolean z2 = this.F;
        boolean z3 = this.x;
        if (i3 != 0 && !z2) {
            if (!this.J) {
                if (i < arrayList.size()) {
                    int size = ((ArrayList) hashMap.get(arrayList.get(i))).size();
                    return (i != arrayList.size() - 1 || z3) ? size + 1 : size;
                }
                if (z3) {
                }
            }
            return 1;
        }
        boolean z4 = this.J;
        if (i == 0) {
            if (z4) {
                return 2;
            }
            return z2 ? 3 : 4;
        }
        if (!z4) {
            if (this.G != 2) {
                int i4 = i - 1;
                if (i4 < arrayList.size()) {
                    int size2 = ((ArrayList) hashMap.get(arrayList.get(i4))).size();
                    arrayList.size();
                    return size2;
                }
            } else if (i == 1) {
                if (this.E.isEmpty()) {
                    return 0;
                }
                return this.E.size();
            }
            if (z3) {
                return 0;
            }
            return ix2.r(i2).b0.size();
        }
        return 1;
    }

    @Override // gc9
    public final int N(int i, int i2) {
        return Objects.hash(Integer.valueOf(i * (-49612)), O(i, i2));
    }

    @Override // gc9
    public final Object O(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        boolean z = this.L;
        int i4 = this.r;
        if (z && i == 1 && i2 > 1 && i2 - 2 < ix2.r(i4).b0.size()) {
            return ix2.r(i4).b0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        ix2 r = ix2.r(i4);
        if (i5 == 2) {
            hashMap = r.j0;
            arrayList = ix2.r(i4).k0;
        } else {
            hashMap = r.h0;
            arrayList = ix2.r(i4).i0;
        }
        if (i5 != 0 && !this.F) {
            if (i >= arrayList.size()) {
                return null;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
            if (i2 < arrayList2.size()) {
                return yg7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
            }
            return null;
        }
        if (i == 0) {
            return null;
        }
        if (this.G != 2) {
            int i6 = i - 1;
            if (i6 < arrayList.size()) {
                ArrayList arrayList3 = (ArrayList) hashMap.get(arrayList.get(i6));
                if (i2 < arrayList3.size()) {
                    return yg7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i2)).user_id));
                }
                return null;
            }
        } else if (i == 1) {
            if (i2 < this.E.size()) {
                return yg7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) this.E.get(i2)).user_id));
            }
            return null;
        }
        if (!this.x || i2 < 0 || i2 >= ix2.r(i4).b0.size()) {
            return null;
        }
        return ix2.r(i4).b0.get(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007d A[RETURN] */
    @Override // gc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int P(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        if (this.L) {
            if (i == 0) {
                return 4;
            }
            if (i != 1) {
                return 8;
            }
            if (i2 != 0) {
                return i2 != 1 ? 8 : 7;
            }
            return 5;
        }
        int i3 = this.r;
        int i4 = this.w;
        ix2 r = ix2.r(i3);
        if (i4 == 2) {
            hashMap = r.j0;
            arrayList = ix2.r(i3).k0;
        } else {
            hashMap = r.h0;
            arrayList = ix2.r(i3).i0;
        }
        boolean z = this.F;
        if (i4 == 0 || z) {
            if (i == 0) {
                if (z) {
                    if (i2 == 1) {
                        return 5;
                    }
                    if (i2 == 2) {
                        byte b = this.G;
                        return (b == 1 || b == 2) ? 7 : 2;
                    }
                } else if (this.x) {
                    if (i2 >= 2) {
                        if (i2 == 2) {
                            return 5;
                        }
                        if (i2 == 3) {
                            if (this.J) {
                                return 5;
                            }
                            byte b2 = this.G;
                            if (b2 == 1 || b2 == 2) {
                                return 7;
                            }
                        }
                    }
                } else {
                    if (i2 == 2) {
                        return 5;
                    }
                    if (i2 == 3) {
                        if (this.J) {
                            return 5;
                        }
                        byte b3 = this.G;
                        if (b3 == 1 || b3 == 2) {
                            return 7;
                        }
                    }
                }
            } else {
                if (this.J) {
                    return 4;
                }
                if (this.G != 2) {
                    int i5 = i - 1;
                    if (i5 < arrayList.size()) {
                        if (i2 < ((ArrayList) hashMap.get(arrayList.get(i5))).size()) {
                            return 0;
                        }
                    }
                } else if (i == 1) {
                    if (i2 < this.E.size()) {
                        return 0;
                    }
                }
            }
            return 1;
        }
        if (this.J) {
            return 4;
        }
        if (i2 < ((ArrayList) hashMap.get(arrayList.get(i))).size()) {
            return 0;
        }
        return 3;
    }

    @Override // gc9
    public final View T(int i, View view) {
        int i2 = this.w;
        int i3 = this.r;
        ix2.r(i3);
        ix2 r = ix2.r(i3);
        ArrayList arrayList = i2 == 2 ? r.k0 : r.i0;
        View view2 = view;
        if (view == null) {
            p66 p66Var = new p66(this.s);
            p66Var.setLayoutParams(new ViewGroup.LayoutParams(ol.M(76.0f), ol.M(64.0f)));
            TextView textView = new TextView(p66Var.getContext());
            p66Var.a = textView;
            wt2.t(textView, 1, 22.0f);
            uub.X(textView, wtb.B6, null);
            textView.setGravity(17);
            p66Var.addView(textView, sye.d(-1, -1.0f, ds7.D1, 12.0f, 0.0f, 0.0f, 0.0f));
            this.O.add(p66Var);
            view2 = p66Var;
        }
        p66 p66Var2 = (p66) view2;
        float f = this.N;
        if (f > 0.0f) {
            p66Var2.setLetterTextSize(f);
        }
        p66Var2.setLetterProgress(this.M);
        if (this.G == 2 || this.I || this.J) {
            p66Var2.setLetter("");
            return view2;
        }
        if (i2 != 0 && !this.F) {
            if (i < arrayList.size()) {
                p66Var2.setLetter((String) arrayList.get(i));
                return view2;
            }
            p66Var2.setLetter("");
            return view2;
        }
        if (i == 0) {
            p66Var2.setLetter("");
            return view2;
        }
        int i4 = i - 1;
        if (i4 < arrayList.size()) {
            p66Var2.setLetter((String) arrayList.get(i4));
            return view2;
        }
        p66Var2.setLetter("");
        return view2;
    }

    @Override // gc9
    public final boolean V(int i, int i2, od9 od9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (!this.L) {
            int i3 = this.r;
            int i4 = this.w;
            ix2 r = ix2.r(i3);
            if (i4 == 2) {
                hashMap = r.j0;
                arrayList = ix2.r(i3).k0;
            } else {
                hashMap = r.h0;
                arrayList = ix2.r(i3).i0;
            }
            boolean z = this.F;
            if (i4 == 0 || z) {
                if (i == 0) {
                    if (z) {
                        if (i2 >= 1) {
                            return false;
                        }
                    } else if (this.x) {
                        if (i2 >= 2) {
                            return false;
                        }
                    } else if (i2 >= 3) {
                        return false;
                    }
                } else {
                    if (this.J) {
                        return false;
                    }
                    if (this.G != 2) {
                        int i5 = i - 1;
                        if (i5 < arrayList.size() && i2 >= ((ArrayList) hashMap.get(arrayList.get(i5))).size()) {
                            return false;
                        }
                    } else if (i == 1 && i2 >= this.E.size()) {
                        return false;
                    }
                }
            } else if (this.J || i2 >= ((ArrayList) hashMap.get(arrayList.get(i))).size()) {
                return false;
            }
        } else if (i != 1 || i2 <= 1) {
            return false;
        }
        return true;
    }

    @Override // gc9
    public final void W(int i, int i2, od9 od9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = od9Var.f;
        View view = od9Var.a;
        int i4 = 7;
        boolean z = this.F;
        int i5 = this.r;
        if (i3 == 0) {
            ugc ugcVar = (ugc) view;
            ugcVar.U.a = false;
            if (this.G != 2 && !this.I) {
                i4 = 58;
            }
            ugcVar.b(i4, 1);
            if (this.G == 2) {
                arrayList2 = this.E;
            } else {
                int i6 = this.w;
                ix2 r = ix2.r(i5);
                if (i6 == 2) {
                    hashMap = r.j0;
                    arrayList = ix2.r(i5).k0;
                } else {
                    hashMap = r.h0;
                    arrayList = ix2.r(i5).i0;
                }
                arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - ((i6 == 0 || z) ? 1 : 0)));
            }
            TLRPC.User X1 = yg7.s1(i5).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
            ugcVar.d(X1, null, null, false);
            ugcVar.c(this.y.h(X1.id) >= 0, false);
            return;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                g95 g95Var = (g95) view;
                byte b = this.G;
                if (b == 0) {
                    g95Var.setText(of6.M0(2131751737, null));
                    return;
                } else if (b == 1) {
                    g95Var.setText(of6.M0(2131744999, null));
                    return;
                } else {
                    g95Var.setText(of6.M0(2131745000, null));
                    return;
                }
            }
            if (i3 == 4) {
                view.setPadding(0, ol.M(!this.K ? 96.0f : 25.0f), 0, ol.M(18.0f));
                return;
            }
            if (i3 != 7) {
                if (i3 == 8) {
                    hx5 hx5Var = (hx5) view;
                    int i7 = i2 - 2;
                    if (i7 < 0 || i7 >= ix2.r(i5).b0.size()) {
                        return;
                    }
                    hx5Var.a((fx2) ix2.r(i5).b0.get(i7), null);
                    return;
                }
                return;
            }
            fj5 fj5Var = (fj5) view;
            if (this.L && i2 == 1 && i == 1) {
                fj5Var.setText(of6.M0(2131748897, null));
                return;
            } else if (this.G == 1) {
                fj5Var.setText(of6.M0(2131744999, null));
                return;
            } else {
                fj5Var.setText(of6.M0(2131745000, null));
                return;
            }
        }
        pqb pqbVar = (pqb) view;
        boolean z2 = this.x;
        if (z2 || !z) {
            int i8 = wtb.G6;
            pqbVar.g(i8, i8);
        } else {
            int i9 = wtb.Zl;
            pqbVar.g(i9, i9);
        }
        if (i != 0) {
            fx2 fx2Var = (fx2) ix2.r(i5).b0.get(i2);
            String str = fx2Var.i;
            if (str != null) {
                String str2 = fx2Var.j;
                if (str2 != null) {
                    pqbVar.k(fx2Var.i + " " + fx2Var.j, false);
                    return;
                }
                if (str2 == null) {
                    pqbVar.k(str, false);
                    return;
                }
            }
            pqbVar.k(fx2Var.j, false);
            return;
        }
        if (z2) {
            if (i2 == 0) {
                pqbVar.r(of6.M0(2131748897, null), "", false, R.drawable.settings_invite, -14899731, -15431455, false);
                return;
            } else {
                if (i2 == 1) {
                    pqbVar.r(of6.M0(2131746083, null), "", false, R.drawable.settings_calls, -11154873, -14175180, false);
                    return;
                }
                return;
            }
        }
        if (z) {
            if (this.H) {
                pqbVar.o(R.drawable.msg_link2, of6.M0(2131752366, null), false);
                return;
            } else {
                pqbVar.o(R.drawable.msg_link2, of6.M0(2131748856, null), false);
                return;
            }
        }
        if (i2 == 0) {
            pqbVar.r(of6.M0(2131748016, null), "", false, R.drawable.settings_group, -14899731, -15431455, false);
        } else if (i2 == 1) {
            pqbVar.r(of6.M0(2131748029, null), "", false, R.drawable.settings_channel, -11154873, -14175180, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(int i, boolean z) {
        this.G = i;
        if (i != 2) {
            f();
            return;
        }
        if (this.E == null || z) {
            int i2 = this.r;
            this.E = new ArrayList(ix2.r(i2).f0);
            long j = xgc.h(i2).n;
            int size = this.E.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                if (((TLRPC.TL_contact) this.E.get(i3)).user_id == j) {
                    this.E.remove(i3);
                    break;
                }
                i3++;
            }
        }
        Z();
    }

    public final void Z() {
        int i = this.r;
        if (this.E == null) {
            return;
        }
        try {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            Collections.sort(this.E, new jw2(yg7.s1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.s;
        if (i == 0) {
            ugc ugcVar = new ugc(context, 58, 1, false);
            ugcVar.setCallCellStyle(58);
            view = ugcVar;
        } else if (i == 1) {
            view = new pqb(context);
        } else if (i == 2) {
            view = new g95(context, null);
        } else if (i == 3) {
            View ir3Var = new ir3(context, null);
            ir3Var.setPadding(ol.M(of6.a0 ? 28.0f : 72.0f), ol.M(8.0f), ol.M(of6.a0 ? 72.0f : 28.0f), ol.M(8.0f));
            view = ir3Var;
        } else if (i == 4) {
            FrameLayout euVar = new eu(this, context, viewGroup, (byte) 9);
            euVar.addView(new jx2(context), sye.e(-1, -2, 17));
            euVar.setLayoutParams(new ad9(-1, -2));
            euVar.setTag(-33024);
            view = euVar;
        } else if (i == 7) {
            view = new fj5(this.s, wtb.L6, 21, 14, 5, false, false, null);
        } else if (i == 8) {
            view = new hx5(context, false);
        } else if (i != 9) {
            view = new eia(context, (cn9) null);
        } else {
            View h82Var = new h82(context, (byte) 5);
            h82Var.setId(9);
            h82Var.setTag(-33024);
            view = h82Var;
        }
        return new vb9(view);
    }
}

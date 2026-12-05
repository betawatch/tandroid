// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qh2 extends sd9 {
    public final /* synthetic */ rh2 E;
    public final Context c;
    public final j2a h;
    public ph2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public lm6 e = new lm6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public qh2(rh2 rh2Var, Context context) {
        this.E = rh2Var;
        this.c = context;
        j2a j2aVar = new j2a(true);
        this.h = j2aVar;
        j2aVar.a = new oh2(this);
    }

    @Override // yd9
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f != 1;
    }

    public final TLObject E(int i) {
        j2a j2aVar = this.h;
        ArrayList arrayList = j2aVar.e;
        ArrayList arrayList2 = j2aVar.g;
        int size = arrayList2.size();
        if (size != 0) {
            int i2 = size + 1;
            if (i2 > i) {
                if (i != 0) {
                    return (TLObject) arrayList2.get(i - 1);
                }
                return null;
            }
            i -= i2;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i3 = size2 + 1;
            if (i3 > i) {
                if (i != 0) {
                    return (TLObject) this.d.get(i - 1);
                }
                return null;
            }
            i -= i3;
        }
        int size3 = arrayList.size();
        if (size3 == 0 || size3 + 1 <= i || i == 0) {
            return null;
        }
        return (TLObject) arrayList.get(i - 1);
    }

    public final void F(String str) {
        if (this.n != null) {
            Utilities.g.a(this.n);
            this.n = null;
        }
        this.d.clear();
        this.e.b();
        this.f.clear();
        this.h.f(null, null);
        j2a j2aVar = this.h;
        rh2 rh2Var = this.E;
        byte b = 0;
        j2aVar.g(null, rh2Var.O != 0, false, true, false, ne2.T(rh2Var.n) ? this.E.N : 0L, false, this.E.O, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.E.b.e(true, true);
        vq3 vq3Var = Utilities.g;
        ph2 ph2Var = new ph2(this, str, b);
        this.n = ph2Var;
        vq3Var.c(ph2Var, 300L);
    }

    @Override // yd9
    public final int b() {
        return this.r;
    }

    @Override // yd9
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // yd9
    public final void f() {
        su suVar;
        this.r = 0;
        j2a j2aVar = this.h;
        int size = j2aVar.g.size();
        if (size != 0) {
            this.w = 0;
            this.r = size + 1 + this.r;
        } else {
            this.w = -1;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i = this.r;
            this.x = i;
            this.r = size2 + 1 + i;
        } else {
            this.x = -1;
        }
        int size3 = j2aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        rh2 rh2Var = this.E;
        if (rh2Var.o1 && (suVar = rh2Var.c) != null) {
            yd9 adapter = suVar.getAdapter();
            qh2 qh2Var = rh2Var.e;
            if (adapter != qh2Var) {
                su suVar2 = rh2Var.c;
                suVar2.X1 = true;
                suVar2.Y1 = false;
                suVar2.setAdapter(qh2Var);
                rh2Var.c.setFastScrollVisible(false);
                rh2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0146 A[Catch: Exception -> 0x015e, TryCatch #0 {Exception -> 0x015e, blocks: (B:69:0x0135, B:71:0x0146, B:73:0x014c, B:74:0x0151, B:76:0x014f), top: B:68:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, wn6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        String str;
        TLObject tLObject;
        int size;
        String str2;
        boolean z;
        CharSequence charSequence;
        boolean z2;
        int i2;
        ?? r15;
        int A1;
        int size2;
        String str3;
        int A12;
        int size3;
        int i3;
        int i4 = ue9Var.f;
        View view = ue9Var.a;
        rh2 rh2Var = this.E;
        if (i4 != 0) {
            if (i4 == 1) {
                q95 q95Var = (q95) view;
                if (i != this.w) {
                    if (i == this.y) {
                        q95Var.setText(ag6.M0(2131749298, null));
                        return;
                    } else {
                        if (i == this.x) {
                            q95Var.setText(ag6.M0(2131751737, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = rh2Var.O;
                if (i5 == 0) {
                    q95Var.setText(ag6.M0(2131752417, null));
                    return;
                }
                if (i5 == 3) {
                    q95Var.setText(ag6.M0(2131752266, null));
                    return;
                } else if (rh2Var.s) {
                    q95Var.setText(ag6.M0(2131752247, null));
                    return;
                } else {
                    q95Var.setText(ag6.M0(2131752341, null));
                    return;
                }
            }
            return;
        }
        TLObject E = E(i);
        boolean z3 = E instanceof TLRPC.User;
        TLObject tLObject2 = E;
        if (!z3) {
            if (E instanceof TLRPC.ChannelParticipant) {
                long C1 = e97.C1(((TLRPC.ChannelParticipant) E).peer);
                if (C1 >= 0) {
                    TLRPC.User X1 = rh2Var.getMessagesController().X1(Long.valueOf(C1));
                    tLObject2 = X1;
                    if (X1 != null) {
                        str = bjc.p(X1);
                        tLObject = X1;
                    }
                } else {
                    TLRPC.Chat M0 = rh2Var.getMessagesController().M0(Long.valueOf(-C1));
                    tLObject2 = M0;
                    if (M0 != null) {
                        str = ne2.K(M0, false);
                        tLObject = M0;
                    }
                }
                j2a j2aVar = this.h;
                size = j2aVar.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = j2aVar.n;
                        z = true;
                        if (!z && (size3 = this.d.size()) != 0) {
                            i3 = size3 + 1;
                            if (i3 <= i) {
                                charSequence = (CharSequence) this.f.get(i - 1);
                                if (charSequence != null && !TextUtils.isEmpty(str)) {
                                    if (charSequence.toString().startsWith("@" + str)) {
                                        i2 = i;
                                        z2 = true;
                                        r15 = 0;
                                        if (!z2 && str != null && (size2 = j2aVar.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = j2aVar.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                A12 = pl.A1(str, str3);
                                                if (A12 != -1) {
                                                    int length = str3.length();
                                                    if (A12 == 0) {
                                                        length++;
                                                    } else {
                                                        A12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new jr4(lvb.q6, null), A12, length + A12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                ef4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            A1 = pl.A1(str, str2);
                                            if (A1 != -1) {
                                                r15.setSpan(new jr4(lvb.q6, null), A1, str2.length() + A1, 33);
                                            }
                                        }
                                        ?? r14 = (wn6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = j2aVar.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    A12 = pl.A1(str, str3);
                                    if (A12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    A1 = pl.A1(str, str2);
                                    if (A1 != -1) {
                                    }
                                }
                                ?? r142 = (wn6) view;
                                r142.setTag(Integer.valueOf(i2));
                                r142.c(tLObject, r15, charSequence, false);
                            }
                            i -= i3;
                        }
                        charSequence = null;
                        z2 = z;
                        i2 = i;
                        r15 = 0;
                        if (!z2) {
                        }
                        if (str2 != null) {
                        }
                        ?? r1422 = (wn6) view;
                        r1422.setTag(Integer.valueOf(i2));
                        r1422.c(tLObject, r15, charSequence, false);
                    }
                    i -= i6;
                }
                str2 = null;
                z = false;
                if (!z) {
                    i3 = size3 + 1;
                    if (i3 <= i) {
                    }
                }
                charSequence = null;
                z2 = z;
                i2 = i;
                r15 = 0;
                if (!z2) {
                }
                if (str2 != null) {
                }
                ?? r14222 = (wn6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof TLRPC.ChatParticipant)) {
                return;
            } else {
                tLObject2 = rh2Var.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        j2a j2aVar2 = this.h;
        size = j2aVar2.g.size();
        if (size != 0) {
        }
        str2 = null;
        z = false;
        if (!z) {
        }
        charSequence = null;
        z2 = z;
        i2 = i;
        r15 = 0;
        if (!z2) {
        }
        if (str2 != null) {
        }
        ?? r142222 = (wn6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        hvb hvbVar;
        rh2 rh2Var = this.E;
        if (i != 0) {
            hvbVar = ((e) rh2Var).resourceProvider;
            view = new q95(26, hvbVar, this.c);
            view.setBackground(null);
        } else {
            wn6 wn6Var = new wn6(this.c, 2, 2, rh2Var.e1 == 0, null);
            wn6Var.H = true;
            wn6Var.setDelegate(new oh2(this));
            view = wn6Var;
        }
        return new dd9(view);
    }
}

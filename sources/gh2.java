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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gh2 extends t99 {
    public final /* synthetic */ hh2 E;
    public final Context c;
    public final ky9 h;
    public fh2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public zj6 e = new zj6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public gh2(hh2 hh2Var, Context context) {
        this.E = hh2Var;
        this.c = context;
        ky9 ky9Var = new ky9(true);
        this.h = ky9Var;
        ky9Var.a = new eh2(this);
    }

    @Override // aa9
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f != 1;
    }

    public final TLObject E(int i) {
        ky9 ky9Var = this.h;
        ArrayList arrayList = ky9Var.e;
        ArrayList arrayList2 = ky9Var.g;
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
        ky9 ky9Var = this.h;
        hh2 hh2Var = this.E;
        byte b = 0;
        ky9Var.g(null, hh2Var.O != 0, false, true, false, de2.T(hh2Var.n) ? this.E.N : 0L, false, this.E.O, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.E.b.e(true, true);
        aq3 aq3Var = Utilities.g;
        fh2 fh2Var = new fh2(this, str, b);
        this.n = fh2Var;
        aq3Var.d(fh2Var, 300L);
    }

    @Override // aa9
    public final int b() {
        return this.r;
    }

    @Override // aa9
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // aa9
    public final void f() {
        fv fvVar;
        this.r = 0;
        ky9 ky9Var = this.h;
        int size = ky9Var.g.size();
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
        int size3 = ky9Var.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        hh2 hh2Var = this.E;
        if (hh2Var.o1 && (fvVar = hh2Var.c) != null) {
            aa9 adapter = fvVar.getAdapter();
            gh2 gh2Var = hh2Var.e;
            if (adapter != gh2Var) {
                fv fvVar2 = hh2Var.c;
                fvVar2.X1 = true;
                fvVar2.Y1 = false;
                fvVar2.setAdapter(gh2Var);
                hh2Var.c.setFastScrollVisible(false);
                hh2Var.c.setVerticalScrollBarEnabled(true);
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
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, ll6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        String str;
        TLObject tLObject;
        int size;
        String str2;
        boolean z;
        CharSequence charSequence;
        boolean z2;
        int i2;
        ?? r15;
        int y1;
        int size2;
        String str3;
        int y12;
        int size3;
        int i3;
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        hh2 hh2Var = this.E;
        if (i4 != 0) {
            if (i4 == 1) {
                h75 h75Var = (h75) view;
                if (i != this.w) {
                    if (i == this.y) {
                        h75Var.setText(nd6.M0(2131749274, null));
                        return;
                    } else {
                        if (i == this.x) {
                            h75Var.setText(nd6.M0(2131751713, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = hh2Var.O;
                if (i5 == 0) {
                    h75Var.setText(nd6.M0(2131752393, null));
                    return;
                }
                if (i5 == 3) {
                    h75Var.setText(nd6.M0(2131752242, null));
                    return;
                } else if (hh2Var.s) {
                    h75Var.setText(nd6.M0(2131752223, null));
                    return;
                } else {
                    h75Var.setText(nd6.M0(2131752317, null));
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
                long B1 = s67.B1(((TLRPC.ChannelParticipant) E).peer);
                if (B1 >= 0) {
                    TLRPC.User Y1 = hh2Var.getMessagesController().Y1(Long.valueOf(B1));
                    tLObject2 = Y1;
                    if (Y1 != null) {
                        str = nec.p(Y1);
                        tLObject = Y1;
                    }
                } else {
                    TLRPC.Chat N0 = hh2Var.getMessagesController().N0(Long.valueOf(-B1));
                    tLObject2 = N0;
                    if (N0 != null) {
                        str = de2.K(N0, false);
                        tLObject = N0;
                    }
                }
                ky9 ky9Var = this.h;
                size = ky9Var.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = ky9Var.n;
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
                                        if (!z2 && str != null && (size2 = ky9Var.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = ky9Var.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                y12 = hm.y1(str, str3);
                                                if (y12 != -1) {
                                                    int length = str3.length();
                                                    if (y12 == 0) {
                                                        length++;
                                                    } else {
                                                        y12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new kp4(brb.q6, null), y12, length + y12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            y1 = hm.y1(str, str2);
                                            if (y1 != -1) {
                                                r15.setSpan(new kp4(brb.q6, null), y1, str2.length() + y1, 33);
                                            }
                                        }
                                        ?? r14 = (ll6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = ky9Var.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    y12 = hm.y1(str, str3);
                                    if (y12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    y1 = hm.y1(str, str2);
                                    if (y1 != -1) {
                                    }
                                }
                                ?? r142 = (ll6) view;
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
                        ?? r1422 = (ll6) view;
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
                ?? r14222 = (ll6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof TLRPC.ChatParticipant)) {
                return;
            } else {
                tLObject2 = hh2Var.getMessagesController().Y1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        ky9 ky9Var2 = this.h;
        size = ky9Var2.g.size();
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
        ?? r142222 = (ll6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        wqb wqbVar;
        hh2 hh2Var = this.E;
        if (i != 0) {
            wqbVar = ((e) hh2Var).resourceProvider;
            view = new h75(26, wqbVar, this.c);
            view.setBackground(null);
        } else {
            ll6 ll6Var = new ll6(this.c, 2, 2, hh2Var.e1 == 0, null);
            ll6Var.H = true;
            ll6Var.setDelegate(new eh2(this));
            view = ll6Var;
        }
        return new e99(view);
    }
}

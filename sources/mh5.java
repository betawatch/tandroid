// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mh5 extends lc9 {
    public final Context c;
    public final c1a d;
    public kh5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ nh5 x;

    public mh5(nh5 nh5Var, Context context) {
        this.x = nh5Var;
        this.c = context;
        c1a c1aVar = new c1a(true);
        this.d = c1aVar;
        c1aVar.a = new lh5(this);
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        View view = pd9Var.a;
        return !((view instanceof mn6) && this.x.V1.contains(Long.valueOf(((mn6) view).getUserId()))) && pd9Var.f == 0;
    }

    @Override // sc9
    public final int b() {
        return this.f;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // sc9
    public final void f() {
        this.f = 1;
        c1a c1aVar = this.d;
        int size = c1aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = c1aVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006e  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        c1a c1aVar = this.d;
        ArrayList arrayList = c1aVar.e;
        ArrayList arrayList2 = c1aVar.g;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                i95 i95Var = (i95) view;
                if (i == this.s) {
                    i95Var.setText(qf6.M0(2131752341, null));
                    return;
                } else {
                    if (i == this.w) {
                        i95Var.setText(qf6.M0(2131749298, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i3 = this.s;
        if (i3 >= 0 && i > i3) {
            if (i < arrayList2.size() + i3 + 1) {
                tLObject = (TLObject) arrayList2.get((i - this.s) - 1);
                z = tLObject instanceof TLRPC.User;
                nh5 nh5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = ah7.s1(nh5Var.a).X1(Long.valueOf(u87.C1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = ah7.s1(nh5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = mhc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = c1aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = c1aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int A1 = pl.A1(p, str2);
                                if (A1 != -1) {
                                    int length = str2.length();
                                    if (A1 == 0) {
                                        length++;
                                    } else {
                                        A1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(wtb.w0(null, wtb.gh, false)), A1, length + A1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = mhc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int A12 = pl.A1(r, str);
                            if (A12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(wtb.w0(null, wtb.gh, false)), A12, str.length() + A12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        mn6 mn6Var = (mn6) view;
                        mn6Var.setTag(Integer.valueOf(i));
                        mn6Var.setCustomImageVisible(nh5Var.V1.contains(Long.valueOf(X1.id)));
                        mn6Var.c(X1, spannableStringBuilder, p, false);
                    }
                    i -= i4;
                }
                str = null;
                z2 = false;
                if (z2) {
                }
                p = null;
                if (str != null) {
                }
                mn6 mn6Var2 = (mn6) view;
                mn6Var2.setTag(Integer.valueOf(i));
                mn6Var2.setCustomImageVisible(nh5Var.V1.contains(Long.valueOf(X1.id)));
                mn6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                nh5 nh5Var2 = this.x;
                if (z) {
                }
                String p2 = mhc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                }
                str = null;
                z2 = false;
                if (z2) {
                }
                p2 = null;
                if (str != null) {
                }
                mn6 mn6Var22 = (mn6) view;
                mn6Var22.setTag(Integer.valueOf(i));
                mn6Var22.setCustomImageVisible(nh5Var2.V1.contains(Long.valueOf(X1.id)));
                mn6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        nh5 nh5Var22 = this.x;
        if (z) {
        }
        String p22 = mhc.p(X1);
        size = arrayList2.size();
        if (size != 0) {
        }
        str = null;
        z2 = false;
        if (z2) {
        }
        p22 = null;
        if (str != null) {
        }
        mn6 mn6Var222 = (mn6) view;
        mn6Var222.setTag(Integer.valueOf(i));
        mn6Var222.setCustomImageVisible(nh5Var22.V1.contains(Long.valueOf(X1.id)));
        mn6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, i95] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        mn6 mn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? i95Var = new i95(context, null);
                uub.h(wtb.ah, null, i95Var);
                i95Var.setTextColor(wtb.Hh);
                mn6Var = i95Var;
            } else if (i != 2) {
                mn6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new bd9(-1, pl.M(56.0f)));
                mn6Var = view;
            }
        } else {
            mn6 mn6Var2 = new mn6(this.c, 2, 2, false, null);
            mn6Var2.setCustomRightImage(R.drawable.msg_invited);
            mn6Var2.setNameColor(wtb.w0(null, wtb.eh, false));
            int w0 = wtb.w0(null, wtb.ch, false);
            int w02 = wtb.w0(null, wtb.gh, false);
            mn6Var2.P = true;
            mn6Var2.I = w0;
            mn6Var2.J = w02;
            mn6Var2.setDividerColor(wtb.kh);
            mn6Var = mn6Var2;
        }
        return new wb9(mn6Var);
    }
}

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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fk5 extends jf9 {
    public final Context c;
    public final v3a d;
    public ek5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ gk5 x;

    public fk5(gk5 gk5Var, Context context) {
        this.x = gk5Var;
        this.c = context;
        v3a v3aVar = new v3a(true);
        this.d = v3aVar;
        v3aVar.a = new mk4(this);
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof kq6) {
            ((kq6) view).a();
        }
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        View view = kg9Var.a;
        return !((view instanceof kq6) && this.x.Y1.contains(Long.valueOf(((kq6) view).getUserId()))) && kg9Var.f == 0;
    }

    @Override // of9
    public final int b() {
        return this.f;
    }

    @Override // of9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // of9
    public final void f() {
        this.f = 1;
        v3a v3aVar = this.d;
        int size = v3aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = v3aVar.e.size();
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        TLObject tLObject;
        boolean z;
        qzc b2;
        int size;
        String str;
        boolean z2;
        int size2;
        v3a v3aVar = this.d;
        ArrayList arrayList = v3aVar.e;
        ArrayList arrayList2 = v3aVar.g;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                id5 id5Var = (id5) view;
                if (i == this.s) {
                    id5Var.setText(ki6.M0(2131752308, null));
                    return;
                } else {
                    if (i == this.w) {
                        id5Var.setText(ki6.M0(2131749194, null));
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
                z = tLObject instanceof qzc;
                gk5 gk5Var = this.x;
                if (z) {
                    b2 = (qzc) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    b2 = gj7.w1(gk5Var.a).b2(Long.valueOf(xa7.G1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    b2 = gj7.w1(gk5Var.a).b2(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = n6f.p(b2);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = v3aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = v3aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int C1 = nm.C1(p, str2);
                                if (C1 != -1) {
                                    int length = str2.length();
                                    if (C1 == 0) {
                                        length++;
                                    } else {
                                        C1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(aje.v0(null, aje.Yg, false)), C1, length + C1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = n6f.r(b2);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int C12 = nm.C1(r, str);
                            if (C12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(aje.v0(null, aje.Yg, false)), C12, str.length() + C12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        kq6 kq6Var = (kq6) view;
                        kq6Var.setTag(Integer.valueOf(i));
                        kq6Var.setCustomImageVisible(gk5Var.Y1.contains(Long.valueOf(b2.id)));
                        kq6Var.c(b2, spannableStringBuilder, p, false);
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
                kq6 kq6Var2 = (kq6) view;
                kq6Var2.setTag(Integer.valueOf(i));
                kq6Var2.setCustomImageVisible(gk5Var.Y1.contains(Long.valueOf(b2.id)));
                kq6Var2.c(b2, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof qzc;
                gk5 gk5Var2 = this.x;
                if (z) {
                }
                String p2 = n6f.p(b2);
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
                kq6 kq6Var22 = (kq6) view;
                kq6Var22.setTag(Integer.valueOf(i));
                kq6Var22.setCustomImageVisible(gk5Var2.Y1.contains(Long.valueOf(b2.id)));
                kq6Var22.c(b2, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof qzc;
        gk5 gk5Var22 = this.x;
        if (z) {
        }
        String p22 = n6f.p(b2);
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
        kq6 kq6Var222 = (kq6) view;
        kq6Var222.setTag(Integer.valueOf(i));
        kq6Var222.setCustomImageVisible(gk5Var22.Y1.contains(Long.valueOf(b2.id)));
        kq6Var222.c(b2, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, id5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        kq6 kq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? id5Var = new id5(context, null);
                cke.h(aje.Sg, null, id5Var);
                id5Var.setTextColor(aje.zh);
                kq6Var = id5Var;
            } else if (i != 2) {
                kq6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new wf9(-1, nm.M(56.0f)));
                kq6Var = view;
            }
        } else {
            kq6 kq6Var2 = new kq6(2, 2, null, this.c, false);
            kq6Var2.setCustomRightImage(R.drawable.msg_invited);
            kq6Var2.setNameColor(aje.v0(null, aje.Wg, false));
            int v0 = aje.v0(null, aje.Ug, false);
            int v02 = aje.v0(null, aje.Yg, false);
            kq6Var2.S = true;
            kq6Var2.L = v0;
            kq6Var2.M = v02;
            kq6Var2.setDividerColor(aje.ch);
            kq6Var = kq6Var2;
        }
        return new ue9(kq6Var);
    }
}

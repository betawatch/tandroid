// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c03 extends ff9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ f03 x;

    public c03(f03 f03Var, Context context, ArrayList arrayList, boolean z) {
        Comparator uaVar;
        this.x = f03Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                b03 b03Var = (b03) arrayList.get(i);
                String upperCase = b03Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(b03Var);
            }
        } else {
            try {
                InputStream open = a.b.getResources().getAssets().open("countries.txt");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    String[] split = readLine.split(";");
                    b03 b03Var2 = new b03();
                    b03Var2.a = split[2];
                    b03Var2.c = split[0];
                    String str = split[1];
                    b03Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = b03Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(b03Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(ki6.D0().y != null ? ki6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            uaVar = new jp0(collator, (byte) 0);
        } else {
            uaVar = new ua((byte) 9);
        }
        Collections.sort(this.w, uaVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new kp0(uaVar, (byte) 2));
        }
    }

    @Override // se9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // ff9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // ff9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // ff9
    public final int R() {
        return this.w.size();
    }

    @Override // ff9
    public final View T(int i, View view) {
        return null;
    }

    @Override // ff9
    public final boolean V(int i, int i2, kg9 kg9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // ff9
    public final void W(int i, int i2, kg9 kg9Var) {
        if (kg9Var.f == 0) {
            b03 b03Var = (b03) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            rhe rheVar = (rhe) kg9Var.a;
            String str = null;
            CharSequence m = nz3.m(f03.i0(b03Var), rheVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + b03Var.c;
            }
            rheVar.c(m, str, false, false);
        }
    }

    @Override // ff9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final b03 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (b03) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View h0;
        Context context = this.r;
        if (i != 0) {
            h0 = new ws3(context, null);
            h0.setPadding(nm.M(24.0f), nm.M(8.0f), nm.M(24.0f), nm.M(8.0f));
        } else {
            h0 = f03.h0(context);
        }
        return new ue9(h0);
    }
}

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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e03 extends od9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ h03 x;

    public e03(h03 h03Var, Context context, ArrayList arrayList, boolean z) {
        Comparator taVar;
        this.x = h03Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                d03 d03Var = (d03) arrayList.get(i);
                String upperCase = d03Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(d03Var);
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
                    d03 d03Var2 = new d03();
                    d03Var2.a = split[2];
                    d03Var2.c = split[0];
                    String str = split[1];
                    d03Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = d03Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(d03Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(ag6.D0().y != null ? ag6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            taVar = new io0(collator, (byte) 0);
        } else {
            taVar = new ta((byte) 9);
        }
        Collections.sort(this.w, taVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new jo0(taVar, (byte) 2));
        }
    }

    @Override // bd9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // bd9
    public final void G(td9 td9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // od9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // od9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // od9
    public final int R() {
        return this.w.size();
    }

    @Override // od9
    public final View T(int i, View view) {
        return null;
    }

    @Override // od9
    public final boolean V(int i, int i2, ue9 ue9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // od9
    public final void W(int i, int i2, ue9 ue9Var) {
        if (ue9Var.f == 0) {
            d03 d03Var = (d03) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            bub bubVar = (bub) ue9Var.a;
            String str = null;
            CharSequence m = ux3.m(h03.a0(d03Var), bubVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + d03Var.c;
            }
            bubVar.c(m, str, false, false);
        }
    }

    @Override // od9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final d03 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (d03) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View Z;
        Context context = this.r;
        if (i != 0) {
            Z = new jr3(context, null);
            Z.setPadding(pl.M(24.0f), pl.M(8.0f), pl.M(24.0f), pl.M(8.0f));
        } else {
            Z = h03.Z(context);
        }
        return new dd9(Z);
    }
}

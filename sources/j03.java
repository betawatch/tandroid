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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j03 extends xd9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ m03 x;

    public j03(m03 m03Var, Context context, ArrayList arrayList, boolean z) {
        Comparator vaVar;
        this.x = m03Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                i03 i03Var = (i03) arrayList.get(i);
                String upperCase = i03Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(i03Var);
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
                    i03 i03Var2 = new i03();
                    i03Var2.a = split[2];
                    i03Var2.c = split[0];
                    String str = split[1];
                    i03Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = i03Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(i03Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(fg6.D0().y != null ? fg6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            vaVar = new no0(collator, (byte) 0);
        } else {
            vaVar = new va((byte) 9);
        }
        Collections.sort(this.w, vaVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new oo0(vaVar, (byte) 2));
        }
    }

    @Override // kd9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // kd9
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // xd9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // xd9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // xd9
    public final int R() {
        return this.w.size();
    }

    @Override // xd9
    public final View T(int i, View view) {
        return null;
    }

    @Override // xd9
    public final boolean V(int i, int i2, ef9 ef9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // xd9
    public final void W(int i, int i2, ef9 ef9Var) {
        if (ef9Var.f == 0) {
            i03 i03Var = (i03) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            iub iubVar = (iub) ef9Var.a;
            String str = null;
            CharSequence m = yx3.m(m03.a0(i03Var), iubVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + i03Var.c;
            }
            iubVar.c(m, str, false, false);
        }
    }

    @Override // xd9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final i03 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (i03) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View Z;
        Context context = this.r;
        if (i != 0) {
            Z = new or3(context, null);
            Z.setPadding(ul.M(24.0f), ul.M(8.0f), ul.M(24.0f), ul.M(8.0f));
        } else {
            Z = m03.Z(context);
        }
        return new md9(Z);
    }
}

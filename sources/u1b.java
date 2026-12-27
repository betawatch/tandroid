// default package

import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u1b {
    public Context a;
    public String b;
    public Intent[] c;
    public ComponentName d;
    public CharSequence e;
    public CharSequence f;
    public CharSequence g;
    public IconCompat h;
    public sm8[] i;
    public Set j;
    public ar6 k;
    public boolean l;
    public int m;
    public PersistableBundle n;

    public static ArrayList a(Context context, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new t1b(context, (ShortcutInfo) it.next()).a());
        }
        return arrayList;
    }

    public final Intent b() {
        return this.c[r1.length - 1];
    }

    public final ShortcutInfo c() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.a, this.b).setShortLabel(this.e).setIntents(this.c);
        IconCompat iconCompat = this.h;
        if (iconCompat != null) {
            intents.setIcon(svg.a(iconCompat, this.a));
        }
        if (!TextUtils.isEmpty(this.f)) {
            intents.setLongLabel(this.f);
        }
        if (!TextUtils.isEmpty(this.g)) {
            intents.setDisabledMessage(this.g);
        }
        ComponentName componentName = this.d;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.j;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.m);
        PersistableBundle persistableBundle = this.n;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        int i = 0;
        if (Build.VERSION.SDK_INT >= 29) {
            sm8[] sm8VarArr = this.i;
            if (sm8VarArr != null && sm8VarArr.length > 0) {
                int length = sm8VarArr.length;
                Person[] personArr = new Person[length];
                while (i < length) {
                    sm8 sm8Var = this.i[i];
                    sm8Var.getClass();
                    personArr[i] = fq.G(sm8Var);
                    i++;
                }
                intents.setPersons(personArr);
            }
            ar6 ar6Var = this.k;
            if (ar6Var != null) {
                intents.setLocusId(ar6Var.b);
            }
            intents.setLongLived(this.l);
        } else {
            PersistableBundle persistableBundle2 = this.n;
            if (persistableBundle2 == null) {
                persistableBundle2 = new PersistableBundle();
                this.n = persistableBundle2;
            }
            sm8[] sm8VarArr2 = this.i;
            if (sm8VarArr2 != null && sm8VarArr2.length > 0) {
                persistableBundle2.putInt("extraPersonCount", sm8VarArr2.length);
                while (i < this.i.length) {
                    PersistableBundle persistableBundle3 = this.n;
                    StringBuilder sb = new StringBuilder("extraPerson_");
                    int i2 = i + 1;
                    sb.append(i2);
                    String sb2 = sb.toString();
                    sm8 sm8Var2 = this.i[i];
                    sm8Var2.getClass();
                    PersistableBundle persistableBundle4 = new PersistableBundle();
                    CharSequence charSequence = sm8Var2.a;
                    persistableBundle4.putString("name", charSequence != null ? charSequence.toString() : null);
                    persistableBundle4.putString("uri", sm8Var2.c);
                    persistableBundle4.putString("key", sm8Var2.d);
                    persistableBundle4.putBoolean("isBot", sm8Var2.e);
                    persistableBundle4.putBoolean("isImportant", sm8Var2.f);
                    persistableBundle3.putPersistableBundle(sb2, persistableBundle4);
                    i = i2;
                }
            }
            ar6 ar6Var2 = this.k;
            if (ar6Var2 != null) {
                this.n.putString("extraLocusId", ar6Var2.a);
            }
            this.n.putBoolean("extraLongLived", this.l);
            intents.setExtras(this.n);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            t4.k(intents);
        }
        return intents.build();
    }
}

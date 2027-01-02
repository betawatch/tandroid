// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ldb {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ mdb E;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public k37 z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public ldb(mdb mdbVar, Menu menu) {
        this.E = mdbVar;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        mdb mdbVar = this.E;
        Context context = mdbVar.c;
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.y != null) {
            if (context.isRestricted()) {
                fce.b("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            Object obj = mdbVar.d;
            if (obj == null) {
                obj = mdb.a(context);
                mdbVar.d = obj;
            }
            String str = this.y;
            kdb kdbVar = new kdb();
            kdbVar.b = obj;
            Class<?> cls = obj.getClass();
            try {
                kdbVar.c = cls.getMethod(str, kdb.d);
                menuItem.setOnMenuItemClickListener(kdbVar);
            } catch (Exception e) {
                StringBuilder p = qm8.p("Couldn't resolve menu item onClick handler ", str, " in class ");
                p.append(cls.getName());
                InflateException inflateException = new InflateException(p.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof j37) {
                j37 j37Var = (j37) menuItem;
                j37Var.x = (j37Var.x & (-5)) | 4;
            } else if (menuItem instanceof n37) {
                n37 n37Var = (n37) menuItem;
                ndb ndbVar = n37Var.c;
                try {
                    Method method = n37Var.d;
                    if (method == null) {
                        method = ndbVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        n37Var.d = method;
                    }
                    method.invoke(ndbVar, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str2 = this.x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, mdb.e, mdbVar.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        k37 k37Var = this.z;
        if (k37Var != null) {
            if (menuItem instanceof ndb) {
                ((ndb) menuItem).a(k37Var);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof ndb;
        if (z2) {
            ((ndb) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            e20.l(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((ndb) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            e20.p(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((ndb) menuItem).setAlphabeticShortcut(c, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            e20.k(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((ndb) menuItem).setNumericShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            e20.o(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((ndb) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                e20.n(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((ndb) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                e20.m(menuItem, colorStateList);
            }
        }
    }
}

// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ps implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;

    public ps(db1 db1Var, i88 i88Var, qfb qfbVar, SessionsActivity sessionsActivity) {
        this.e = db1Var;
        this.b = i88Var;
        this.c = qfbVar;
        this.d = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                View view2 = (View) obj2;
                Method method2 = (Method) this.d;
                if (method2 == null) {
                    Context context = view2.getContext();
                    String str2 = (String) obj;
                    while (context != null) {
                        try {
                            if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                                this.d = method;
                                this.e = context;
                                method2 = method;
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                        context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
                    }
                    int id = view2.getId();
                    if (id == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder p = qm8.p("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    p.append(view2.getClass());
                    p.append(str);
                    throw new IllegalStateException(p.toString());
                }
                try {
                    method2.invoke((Context) this.e, view);
                    return;
                } catch (IllegalAccessException e) {
                    cp3.e("Could not execute non-public method for android:onClick", e);
                    return;
                } catch (InvocationTargetException e2) {
                    cp3.e("Could not execute method for android:onClick", e2);
                    return;
                }
            default:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(((SessionsActivity) ((db1) this.e).m1).getParentActivity());
                String M0 = md6.M0(2131743555, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.X = M0;
                bfVar.V = md6.M0(2131754026, null);
                alertDialog$Builder.j(md6.M0(2131743560, null), new k78((Object) this, obj2, obj, (byte) 12));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                ((SessionsActivity) this.d).showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, null);
                    return;
                }
                return;
        }
    }

    public ps(View view, String str) {
        this.b = view;
        this.c = str;
    }
}

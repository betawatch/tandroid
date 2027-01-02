// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lu3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public lu3(qte qteVar) {
        this.a = (byte) 1;
        this.c = qteVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        md6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((qte) this.c).k0 != null) {
            if (((String) this.b) != null && !re9.i0().contains((String) this.b)) {
                z = true;
                findItem.setVisible(z);
            }
            Pattern pattern = q06.a;
        }
        z = false;
        findItem.setVisible(z);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((ou3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                qte qteVar = (qte) obj;
                x7b x7bVar = qteVar.m0;
                if (qteVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (qteVar.w() && qteVar.a()) {
                            if (!qteVar.B()) {
                                CharSequence q = qteVar.q();
                                if (q != null) {
                                    pm.g(q);
                                }
                            }
                            qteVar.t();
                            qteVar.e(true);
                            xdi xdiVar = qteVar.D;
                            if (xdiVar != null) {
                                xdiVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!qteVar.I() && (r = qteVar.r(qteVar.W, false)) != null) {
                            qteVar.u = 0;
                            qteVar.v = r.length();
                            qteVar.t();
                            qteVar.v();
                            pm.r(x7bVar);
                            pm.h3(x7bVar);
                        }
                    } else if (itemId == 3) {
                        if (qteVar.k0 != null) {
                            String language = md6.D0().y.getLanguage();
                            ju juVar = qteVar.k0;
                            CharSequence q2 = qteVar.q();
                            String str = (String) this.b;
                            x7b x7bVar2 = new x7b(this, (byte) 14);
                            l lVar = juVar.a;
                            qaf.R0(lVar.P, lVar.Q, str, language, q2, null, x7bVar2);
                        }
                        qteVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (qteVar.w()) {
                            lte lteVar = qteVar.W;
                            n57 messageObject = lteVar instanceof nb2 ? ((nb2) lteVar).getMessageObject() : null;
                            if (messageObject != null && qteVar.q() != null) {
                                qteVar.H(qteVar.u, qteVar.v, messageObject);
                                qteVar.e(true);
                            }
                        }
                        qteVar.t();
                    } else if (itemId == 16908320) {
                        qteVar.C();
                        qteVar.t();
                    } else if (itemId == 16908322) {
                        qteVar.G();
                        qteVar.t();
                    } else {
                        qteVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((ou3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, md6.M0(2131745971, null));
                menu.add(0, 3, 2, md6.M0(2131743307, null));
                menu.add(0, android.R.id.cut, 3, android.R.string.cut);
                menu.add(0, android.R.id.paste, 4, android.R.string.paste);
                menu.add(0, android.R.id.selectAll, 5, android.R.string.selectAll);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((ou3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        qte qteVar;
        lte lteVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((qte) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((qte) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (lteVar = (qteVar = (qte) this.c).W) != null) {
                    CharSequence r = qteVar.r(lteVar, false);
                    if (!((qte) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((qte) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        qte qteVar2 = (qte) this.c;
                        if (qteVar2.Z || (qteVar2.u <= 0 && qteVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((qte) this.c) instanceof di9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    qte qteVar3 = (qte) this.c;
                    if (qteVar3 instanceof di9) {
                        try {
                            pte pteVar = qteVar3.C;
                            context = pteVar != null ? pteVar.getContext() : a.b;
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                qte qteVar4 = (qte) this.c;
                if (qteVar4.k0 != null) {
                    Pattern pattern = q06.a;
                    if (qteVar4.q() != null) {
                        q06.b(((qte) this.c).q().toString(), new dte(this, menu), new dte(this, menu), false);
                        return true;
                    }
                }
                this.b = null;
                b(menu);
                return true;
        }
    }

    public lu3(ou3 ou3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = ou3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}

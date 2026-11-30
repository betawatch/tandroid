// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class iu3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public iu3(kqb kqbVar) {
        this.a = (byte) 1;
        this.c = kqbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        xd6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((kqb) this.c).k0 == null || ((String) this.b) == null || vh9.b0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((lu3) obj).H(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                kqb kqbVar = (kqb) obj;
                qbb qbbVar = kqbVar.m0;
                if (kqbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (kqbVar.w() && kqbVar.a()) {
                            if (!kqbVar.B()) {
                                CharSequence q = kqbVar.q();
                                if (q != null) {
                                    hl.g(q);
                                }
                            }
                            kqbVar.t();
                            kqbVar.e(true);
                            s4f s4fVar = kqbVar.D;
                            if (s4fVar != null) {
                                s4fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!kqbVar.I() && (r = kqbVar.r(kqbVar.W, false)) != null) {
                            kqbVar.u = 0;
                            kqbVar.v = r.length();
                            kqbVar.t();
                            kqbVar.v();
                            hl.r(qbbVar);
                            hl.d3(qbbVar);
                        }
                    } else if (itemId == 3) {
                        if (kqbVar.k0 != null) {
                            String language = xd6.D0().y.getLanguage();
                            ws wsVar = kqbVar.k0;
                            CharSequence q2 = kqbVar.q();
                            String str = (String) this.b;
                            qbb qbbVar2 = new qbb(this, (byte) 19);
                            o oVar = wsVar.a;
                            p7c.R0(oVar.M, oVar.N, str, language, q2, null, qbbVar2);
                        }
                        kqbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (kqbVar.w()) {
                            fqb fqbVar = kqbVar.W;
                            a77 messageObject = fqbVar instanceof fc2 ? ((fc2) fqbVar).getMessageObject() : null;
                            if (messageObject != null && kqbVar.q() != null) {
                                kqbVar.H(kqbVar.u, kqbVar.v, messageObject);
                                kqbVar.e(true);
                            }
                        }
                        kqbVar.t();
                    } else if (itemId == 16908320) {
                        kqbVar.C();
                        kqbVar.t();
                    } else if (itemId == 16908322) {
                        kqbVar.G();
                        kqbVar.t();
                    } else {
                        kqbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((lu3) this.c).F();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, xd6.M0(2131746159, null));
                menu.add(0, 3, 2, xd6.M0(2131743603, null));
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
                ((lu3) this.c).E();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        kqb kqbVar;
        fqb fqbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((kqb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((kqb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (fqbVar = (kqbVar = (kqb) this.c).W) != null) {
                    CharSequence r = kqbVar.r(fqbVar, false);
                    if (!((kqb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((kqb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        kqb kqbVar2 = (kqb) this.c;
                        if (kqbVar2.Z || (kqbVar2.u <= 0 && kqbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((kqb) this.c) instanceof sl9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    kqb kqbVar3 = (kqb) this.c;
                    if (kqbVar3 instanceof sl9) {
                        try {
                            jqb jqbVar = kqbVar3.C;
                            context = jqbVar != null ? jqbVar.getContext() : a.b;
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
                kqb kqbVar4 = (kqb) this.c;
                if (kqbVar4.k0 == null || kqbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    uve.b(((kqb) this.c).q().toString(), new wpb(this, menu), new wpb(this, menu), false);
                }
                return true;
        }
    }

    public iu3(lu3 lu3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = lu3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}

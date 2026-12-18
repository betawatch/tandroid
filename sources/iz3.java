// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iz3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public iz3(w4c w4cVar) {
        this.a = (byte) 1;
        this.c = w4cVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        on6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((w4c) this.c).k0 == null || ((String) this.b) == null || au9.j0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((lz3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                w4c w4cVar = (w4c) obj;
                stb stbVar = w4cVar.m0;
                if (w4cVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (w4cVar.w() && w4cVar.a()) {
                            if (!w4cVar.B()) {
                                CharSequence q = w4cVar.q();
                                if (q != null) {
                                    cm.g(q);
                                }
                            }
                            w4cVar.t();
                            w4cVar.e(true);
                            anf anfVar = w4cVar.D;
                            if (anfVar != null) {
                                anfVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!w4cVar.I() && (r = w4cVar.r(w4cVar.W, false)) != null) {
                            w4cVar.u = 0;
                            w4cVar.v = r.length();
                            w4cVar.t();
                            w4cVar.v();
                            cm.r(stbVar);
                            cm.f3(stbVar);
                        }
                    } else if (itemId == 3) {
                        if (w4cVar.k0 != null) {
                            String language = on6.D0().y.getLanguage();
                            yt ytVar = w4cVar.k0;
                            CharSequence q2 = w4cVar.q();
                            String str = (String) this.b;
                            stb stbVar2 = new stb(this, (byte) 10);
                            o oVar = ytVar.a;
                            rmc.M0(oVar.P, oVar.Q, str, language, q2, null, stbVar2);
                        }
                        w4cVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (w4cVar.w()) {
                            r4c r4cVar = w4cVar.W;
                            ug7 messageObject = r4cVar instanceof bf2 ? ((bf2) r4cVar).getMessageObject() : null;
                            if (messageObject != null && w4cVar.q() != null) {
                                w4cVar.H(w4cVar.u, w4cVar.v, messageObject);
                                w4cVar.e(true);
                            }
                        }
                        w4cVar.t();
                    } else if (itemId == 16908320) {
                        w4cVar.C();
                        w4cVar.t();
                    } else if (itemId == 16908322) {
                        w4cVar.G();
                        w4cVar.t();
                    } else {
                        w4cVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((lz3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, on6.M0(2131746046, null));
                menu.add(0, 3, 2, on6.M0(2131743478, null));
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
                ((lz3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        w4c w4cVar;
        r4c r4cVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((w4c) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((w4c) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (r4cVar = (w4cVar = (w4c) this.c).W) != null) {
                    CharSequence r = w4cVar.r(r4cVar, false);
                    if (!((w4c) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((w4c) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        w4c w4cVar2 = (w4c) this.c;
                        if (w4cVar2.Z || (w4cVar2.u <= 0 && w4cVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((w4c) this.c) instanceof xx9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    w4c w4cVar3 = (w4c) this.c;
                    if (w4cVar3 instanceof xx9) {
                        try {
                            v4c v4cVar = w4cVar3.C;
                            context = v4cVar != null ? v4cVar.getContext() : a.b;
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
                w4c w4cVar4 = (w4c) this.c;
                if (w4cVar4.k0 == null || w4cVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    tdf.b(((w4c) this.c).q().toString(), new i4c(this, menu), new i4c(this, menu), false);
                }
                return true;
        }
    }

    public iz3(lz3 lz3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = lz3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}

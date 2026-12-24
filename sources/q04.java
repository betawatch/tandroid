// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q04 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public q04(y6c y6cVar) {
        this.a = (byte) 1;
        this.c = y6cVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        xo6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((y6c) this.c).k0 == null || ((String) this.b) == null || rv9.j0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((t04) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                y6c y6cVar = (y6c) obj;
                vub vubVar = y6cVar.m0;
                if (y6cVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (y6cVar.w() && y6cVar.a()) {
                            if (!y6cVar.B()) {
                                CharSequence q = y6cVar.q();
                                if (q != null) {
                                    cn.g(q);
                                }
                            }
                            y6cVar.t();
                            y6cVar.e(true);
                            npf npfVar = y6cVar.D;
                            if (npfVar != null) {
                                npfVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!y6cVar.I() && (r = y6cVar.r(y6cVar.W, false)) != null) {
                            y6cVar.u = 0;
                            y6cVar.v = r.length();
                            y6cVar.t();
                            y6cVar.v();
                            cn.r(vubVar);
                            cn.g3(vubVar);
                        }
                    } else if (itemId == 3) {
                        if (y6cVar.k0 != null) {
                            String language = xo6.D0().y.getLanguage();
                            yu yuVar = y6cVar.k0;
                            CharSequence q2 = y6cVar.q();
                            String str = (String) this.b;
                            vub vubVar2 = new vub(this, (byte) 13);
                            o oVar = yuVar.a;
                            voc.N0(oVar.P, oVar.Q, str, language, q2, null, vubVar2);
                        }
                        y6cVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (y6cVar.w()) {
                            t6c t6cVar = y6cVar.W;
                            fi7 messageObject = t6cVar instanceof eg2 ? ((eg2) t6cVar).getMessageObject() : null;
                            if (messageObject != null && y6cVar.q() != null) {
                                y6cVar.H(y6cVar.u, y6cVar.v, messageObject);
                                y6cVar.e(true);
                            }
                        }
                        y6cVar.t();
                    } else if (itemId == 16908320) {
                        y6cVar.C();
                        y6cVar.t();
                    } else if (itemId == 16908322) {
                        y6cVar.G();
                        y6cVar.t();
                    } else {
                        y6cVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((t04) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, xo6.M0(2131746001, null));
                menu.add(0, 3, 2, xo6.M0(2131743402, null));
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
                ((t04) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        y6c y6cVar;
        t6c t6cVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((y6c) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((y6c) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (t6cVar = (y6cVar = (y6c) this.c).W) != null) {
                    CharSequence r = y6cVar.r(t6cVar, false);
                    if (!((y6c) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((y6c) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        y6c y6cVar2 = (y6c) this.c;
                        if (y6cVar2.Z || (y6cVar2.u <= 0 && y6cVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((y6c) this.c) instanceof pz9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    y6c y6cVar3 = (y6c) this.c;
                    if (y6cVar3 instanceof pz9) {
                        try {
                            x6c x6cVar = y6cVar3.C;
                            context = x6cVar != null ? x6cVar.getContext() : a.b;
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
                y6c y6cVar4 = (y6c) this.c;
                if (y6cVar4.k0 == null || y6cVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    ggf.b(((y6c) this.c).q().toString(), new k6c(this, menu), new k6c(this, menu), false);
                }
                return true;
        }
    }

    public q04(t04 t04Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = t04Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}

// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ga1 implements f06, Serializable {
    public static final Object NO_RECEIVER = fa1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient f06 reflected;
    private final String signature;

    public ga1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // f06
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // f06
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public f06 compute() {
        f06 f06Var = this.reflected;
        if (f06Var != null) {
            return f06Var;
        }
        f06 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public f06 computeReflected() {
        ld9.a.getClass();
        return this;
    }

    @Override // e06
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public g06 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return ld9.a(cls);
        }
        ld9.a.getClass();
        return new wy7(cls);
    }

    @Override // f06
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract f06 getReflected();

    @Override // f06
    public k06 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // f06
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // f06
    public l06 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // f06
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // f06
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // f06
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
